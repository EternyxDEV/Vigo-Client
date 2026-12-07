package fr.vigoria.client.SacBombe;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntitySacBombe extends Entity {

    private int fuse;
    private boolean stopped, exploded;
    private double bounceFactor;

    public EntitySacBombe(World world) {
        super(world);
        this.setSize(0.5F, 0.5F);
        this.yOffset = this.height / 2.0F;
        this.fuse = 50;
        this.stopped = false;
        this.exploded = false;
        this.bounceFactor = 0.6000000238418579D;
    }

    public EntitySacBombe(World world, EntityLivingBase entity) {
        this(world, entity.posX, entity.posY, entity.posZ, entity.rotationYaw, entity.rotationPitch);
    }

    public EntitySacBombe(World world, double posX, double posY, double posZ, float yaw, float pitch) {
        this(world);

        this.setAngles(yaw, 0.0F);
        double force = 0.5D;
        double xHeading = -MathHelper.sin((float) (yaw * Math.PI / 180.0F));
        double zHeading = MathHelper.cos((float) (yaw * Math.PI / 180.0F));
        this.motionX = (force * xHeading * MathHelper.cos((float) (pitch / 180.0F * Math.PI)));
        this.motionY = (-force * MathHelper.sin((float) (pitch / 180.0F * Math.PI)));
        this.motionZ = (force * zHeading * MathHelper.cos((float) (pitch / 180.0F * Math.PI)));

        this.setPosition(posX, posY + 0.8D, posZ);
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
    }

    @Override
    protected void entityInit() {}

    public void onUpdate() {
        if(this.fuse-- <= 0) {
            this.setDead();
            if (!this.worldObj.isClient) {
                this.explode();
            }
        }

        if (!this.stopped && !this.exploded) {
            double prevVelX = this.motionX;
            double prevVelY = this.motionY;
            double prevVelZ = this.motionZ;

            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            this.prevPosZ = this.posZ;

            this.moveEntity(this.motionX, this.motionY, this.motionZ);

            boolean collided = false;
            if (this.motionX != prevVelX) {
                this.motionX = -prevVelX;
                collided = true;
            }
            if (this.motionZ != prevVelZ) {
                this.motionZ = -prevVelZ;
            }
            if (this.motionY != prevVelY) {
                this.motionY = -prevVelY;
                collided = true;
            } else {
                this.motionY -= 0.04D;
            }
            if (collided) {
                this.motionX *= this.bounceFactor;
                this.motionY *= this.bounceFactor;
                this.motionZ *= this.bounceFactor;
            }
            this.motionX *= 0.99D;
            this.motionY *= 0.99D;
            this.motionZ *= 0.99D;

            if(this.onGround) {
                this.stopped = true;
                this.motionX = 0.0D;
                this.motionY = 0.0D;
                this.motionZ = 0.0D;
            }
        }
    }

    private void explode() {
        if (!this.exploded) {
            this.exploded = true;
            this.worldObj.createExplosion(this, this.posX, this.posY, this.posZ, 3.5F, true);
        }
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound reader) {
        this.fuse = reader.getByte("Fuse");
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound writer) {
        writer.setByte("Fuse", (byte)this.fuse);
    }
}
