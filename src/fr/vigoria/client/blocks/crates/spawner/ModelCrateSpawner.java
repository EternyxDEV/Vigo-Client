package fr.vigoria.client.blocks.crates.spawner;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelCrateSpawner extends ModelBase {

	private final ModelRenderer root;
	private final ModelRenderer bone;
	private final ModelRenderer bone5;
	private final ModelRenderer cube_r1;
	private final ModelRenderer cube_r2;
	private final ModelRenderer cube_r3;
	private final ModelRenderer cube_r4;
	private final ModelRenderer bone6;
	private final ModelRenderer cube_r5;
	private final ModelRenderer cube_r6;
	private final ModelRenderer cube_r7;
	private final ModelRenderer piece1;
	private final ModelRenderer cube_r8;
	private final ModelRenderer cube_r9;
	private final ModelRenderer piece2;
	private final ModelRenderer piece3;
	private final ModelRenderer bone2;
	private final ModelRenderer cube_r10;
	private final ModelRenderer cube_r11;
	private final ModelRenderer cube_r12;
	private final ModelRenderer cube_r13;
	private final ModelRenderer cube_r14;
	private final ModelRenderer cube_r15;
	private final ModelRenderer cube_r16;
	private final ModelRenderer cube_r17;
	private final ModelRenderer cube_r18;
	private final ModelRenderer cube_r19;
	private final ModelRenderer cube_r20;
	private final ModelRenderer cube_r21;
	private final ModelRenderer cube_r22;
	private final ModelRenderer bone3;
	private final ModelRenderer cube_r23;
	private final ModelRenderer cube_r24;
	private final ModelRenderer bone9;
	private final ModelRenderer cube_r25;
	private final ModelRenderer cube_r26;
	private final ModelRenderer bone10;
	private final ModelRenderer cube_r27;
	private final ModelRenderer cube_r28;
	private final ModelRenderer bone11;
	private final ModelRenderer cube_r29;
	private final ModelRenderer cube_r30;
	private final ModelRenderer bone12;
	private final ModelRenderer cube_r31;
	private final ModelRenderer cube_r32;
	private final ModelRenderer bone8;
	private final ModelRenderer cube_r33;
	private final ModelRenderer cube_r34;
	private final ModelRenderer bone4;
	private final ModelRenderer cube_r35;
	private final ModelRenderer cube_r36;
	private final ModelRenderer bone7;
	private final ModelRenderer cube_r37;
	private final ModelRenderer cube_r38;

	public ModelCrateSpawner() {
		textureWidth = 128;
		textureHeight = 128;

		root = new ModelRenderer(this);
		root.setRotationPoint(0.0F, 23.5F, 0.0F);
		

		bone = new ModelRenderer(this);
		bone.setRotationPoint(0.0F, 0.0F, 0.0F);
		root.addChild(bone);
		

		bone5 = new ModelRenderer(this);
		bone5.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone.addChild(bone5);
		bone5.cubeList.add(new ModelBox(bone5, 0, 44, -8.668F, -6.94F, -5.788F, 17, 6, 11, -0.1F, false));
		bone5.cubeList.add(new ModelBox(bone5, 50, 20, -7.92F, -8.64F, -5.04F, 15, 7, 10, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 60, 73, -10.08F, -2.16F, -7.2F, 4, 2, 4, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 36, 73, 5.76F, -2.16F, -7.2F, 4, 2, 4, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 20, 73, -10.08F, -2.16F, 2.88F, 4, 2, 4, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 48, 71, 5.76F, -2.16F, 2.88F, 4, 2, 4, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 0, 30, -9.0F, -1.8F, -6.12F, 18, 2, 12, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 0, 61, -2.0F, -6.8F, -6.12F, 4, 5, 1, -0.02F, false));
		bone5.cubeList.add(new ModelBox(bone5, 54, 0, -2.0F, -6.8F, 4.88F, 4, 5, 1, -0.02F, false));
		bone5.cubeList.add(new ModelBox(bone5, 0, 16, -9.0F, -8.28F, -6.12F, 18, 2, 12, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 77, 61, 6.48F, -9.0F, -7.2F, 3, 2, 4, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 48, 77, 6.48F, -9.0F, 2.88F, 3, 2, 4, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 0, 6, -10.08F, -9.0F, -7.2F, 3, 2, 4, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 0, 0, -10.08F, -9.0F, 2.88F, 3, 2, 4, 0.0F, false));

		cube_r1 = new ModelRenderer(this);
		cube_r1.setRotationPoint(8.28F, -6.48F, -5.4F);
		bone5.addChild(cube_r1);
		setRotationAngle(cube_r1, 0.0869F, -0.0076F, 0.0869F);
		cube_r1.cubeList.add(new ModelBox(cube_r1, 0, 16, -1.8F, -1.62F, -1.08F, 2, 7, 2, 0.0F, false));

		cube_r2 = new ModelRenderer(this);
		cube_r2.setRotationPoint(-8.28F, -6.48F, 5.4F);
		bone5.addChild(cube_r2);
		setRotationAngle(cube_r2, -0.0869F, -0.0076F, -0.0869F);
		cube_r2.cubeList.add(new ModelBox(cube_r2, 0, 30, -1.08F, -1.62F, -1.8F, 2, 7, 2, 0.0F, false));

		cube_r3 = new ModelRenderer(this);
		cube_r3.setRotationPoint(8.28F, -6.48F, 5.4F);
		bone5.addChild(cube_r3);
		setRotationAngle(cube_r3, -0.0869F, 0.0076F, 0.0869F);
		cube_r3.cubeList.add(new ModelBox(cube_r3, 0, 44, -1.8F, -1.62F, -1.8F, 2, 7, 2, 0.0F, false));

		cube_r4 = new ModelRenderer(this);
		cube_r4.setRotationPoint(-8.28F, -6.48F, -5.4F);
		bone5.addChild(cube_r4);
		setRotationAngle(cube_r4, 0.0869F, 0.0076F, -0.0869F);
		cube_r4.cubeList.add(new ModelBox(cube_r4, 48, 16, -1.08F, -1.62F, -1.08F, 2, 7, 2, 0.0F, false));

		bone6 = new ModelRenderer(this);
		bone6.setRotationPoint(-0.1044F, -7.0937F, 0.58F);
		bone5.addChild(bone6);
		bone6.cubeList.add(new ModelBox(bone6, 8, 2, -7.5556F, -0.4943F, -0.032F, 2, 0, 2, -0.1F, false));
		bone6.cubeList.add(new ModelBox(bone6, 8, 0, 3.8924F, -0.4943F, -4.136F, 2, 0, 2, -0.1F, false));

		cube_r5 = new ModelRenderer(this);
		cube_r5.setRotationPoint(-2.9705F, -0.2225F, -0.2357F);
		bone6.addChild(cube_r5);
		setRotationAngle(cube_r5, 2.7695F, -1.1164F, -2.5809F);
		cube_r5.cubeList.add(new ModelBox(cube_r5, 17, 79, -1.828F, -0.388F, -1.828F, 3, 1, 3, -0.1F, false));

		cube_r6 = new ModelRenderer(this);
		cube_r6.setRotationPoint(-4.1436F, -0.1063F, -2.164F);
		bone6.addChild(cube_r6);
		setRotationAngle(cube_r6, 0.0F, -0.3491F, 0.0F);
		cube_r6.cubeList.add(new ModelBox(cube_r6, 8, 6, -2.26F, -0.028F, -1.108F, 2, 0, 2, -0.1F, false));

		cube_r7 = new ModelRenderer(this);
		cube_r7.setRotationPoint(4.3259F, -0.1063F, 1.355F);
		bone6.addChild(cube_r7);
		setRotationAngle(cube_r7, 0.1937F, -0.2841F, -0.1257F);
		cube_r7.cubeList.add(new ModelBox(cube_r7, 8, 8, -1.108F, -0.172F, -1.108F, 2, 0, 2, -0.1F, false));

		piece1 = new ModelRenderer(this);
		piece1.setRotationPoint(2.42F, -8.94F, -2.54F);
		bone5.addChild(piece1);
		piece1.cubeList.add(new ModelBox(piece1, 78, 10, -1.5F, -0.5F, -1.5F, 3, 1, 3, 0.0F, false));

		cube_r8 = new ModelRenderer(this);
		cube_r8.setRotationPoint(-4.0F, -0.6F, 2.0F);
		piece1.addChild(cube_r8);
		setRotationAngle(cube_r8, 0.0524F, 0.2443F, 0.4363F);
		cube_r8.cubeList.add(new ModelBox(cube_r8, 71, 74, -1.5F, -0.5F, -2.5F, 3, 1, 5, 0.0F, false));

		cube_r9 = new ModelRenderer(this);
		cube_r9.setRotationPoint(-7.0F, 0.5F, -0.4F);
		piece1.addChild(cube_r9);
		setRotationAngle(cube_r9, 0.0F, -0.3927F, 0.0F);
		cube_r9.cubeList.add(new ModelBox(cube_r9, 77, 67, -1.5F, -0.5F, -1.5F, 3, 1, 3, 0.0F, false));

		piece2 = new ModelRenderer(this);
		piece2.setRotationPoint(-3.58F, -8.94F, 0.46F);
		bone5.addChild(piece2);
		piece2.cubeList.add(new ModelBox(piece2, 77, 53, -1.5F, -0.5F, -1.5F, 3, 1, 3, 0.0F, false));

		piece3 = new ModelRenderer(this);
		piece3.setRotationPoint(4.42F, -8.94F, 1.46F);
		bone5.addChild(piece3);
		piece3.cubeList.add(new ModelBox(piece3, 48, 37, -1.5F, -0.5F, -1.5F, 3, 1, 3, 0.0F, false));

		bone2 = new ModelRenderer(this);
		bone2.setRotationPoint(0.0F, -8.4329F, 6.48F);
		bone.addChild(bone2);
		bone2.cubeList.add(new ModelBox(bone2, 0, 0, -10.08F, -2.3671F, -13.68F, 20, 2, 14, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 70, 0, -3.32F, -3.7271F, -14.37F, 6, 5, 5, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 54, 6, -3.07F, 1.5729F, -14.37F, 2, 1, 3, -0.02F, false));
		bone2.cubeList.add(new ModelBox(bone2, 45, 50, 0.43F, 1.5729F, -14.37F, 2, 1, 3, -0.02F, false));

		cube_r10 = new ModelRenderer(this);
		cube_r10.setRotationPoint(8.46F, -6.48F, -6.48F);
		bone2.addChild(cube_r10);
		setRotationAngle(cube_r10, -0.7854F, 0.0F, 0.0873F);
		cube_r10.cubeList.add(new ModelBox(cube_r10, 54, 0, -1.8F, -2.43F, -2.43F, 3, 2, 10, -0.02F, false));

		cube_r11 = new ModelRenderer(this);
		cube_r11.setRotationPoint(8.46F, -6.48F, -6.48F);
		bone2.addChild(cube_r11);
		setRotationAngle(cube_r11, 0.7854F, 0.0F, 0.0873F);
		cube_r11.cubeList.add(new ModelBox(cube_r11, 0, 61, -1.8F, -2.43F, -8.37F, 3, 2, 10, 0.0F, false));

		cube_r12 = new ModelRenderer(this);
		cube_r12.setRotationPoint(-8.28F, -0.9271F, -1.08F);
		bone2.addChild(cube_r12);
		setRotationAngle(cube_r12, 0.0437F, 0.0019F, 0.0436F);
		cube_r12.cubeList.add(new ModelBox(cube_r12, 16, 61, -2.52F, -1.8F, -2.52F, 5, 3, 5, 0.0F, false));

		cube_r13 = new ModelRenderer(this);
		cube_r13.setRotationPoint(8.28F, -0.9271F, -1.08F);
		bone2.addChild(cube_r13);
		setRotationAngle(cube_r13, 0.0437F, -0.0019F, -0.0436F);
		cube_r13.cubeList.add(new ModelBox(cube_r13, 62, 53, -2.52F, -1.8F, -2.52F, 5, 3, 5, 0.0F, false));

		cube_r14 = new ModelRenderer(this);
		cube_r14.setRotationPoint(8.28F, -0.9271F, -11.88F);
		bone2.addChild(cube_r14);
		setRotationAngle(cube_r14, -0.0437F, 0.0019F, -0.0436F);
		cube_r14.cubeList.add(new ModelBox(cube_r14, 63, 12, -2.52F, -1.8F, -2.52F, 5, 3, 5, 0.0F, false));

		cube_r15 = new ModelRenderer(this);
		cube_r15.setRotationPoint(-8.46F, -6.48F, -6.48F);
		bone2.addChild(cube_r15);
		setRotationAngle(cube_r15, -0.7854F, 0.0F, -0.0873F);
		cube_r15.cubeList.add(new ModelBox(cube_r15, 26, 61, -1.8F, -2.43F, -2.43F, 3, 2, 10, -0.02F, false));

		cube_r16 = new ModelRenderer(this);
		cube_r16.setRotationPoint(-2.3F, -0.7271F, -13.39F);
		bone2.addChild(cube_r16);
		setRotationAngle(cube_r16, 0.0F, 0.0F, -0.7854F);
		cube_r16.cubeList.add(new ModelBox(cube_r16, 0, 67, -1.82F, -1.8F, -0.88F, 3, 3, 1, 0.0F, false));

		cube_r17 = new ModelRenderer(this);
		cube_r17.setRotationPoint(2.3F, -0.7271F, -13.39F);
		bone2.addChild(cube_r17);
		setRotationAngle(cube_r17, 0.0F, 0.0F, 0.7854F);
		cube_r17.cubeList.add(new ModelBox(cube_r17, 15, 73, -1.82F, -1.8F, -0.88F, 3, 3, 1, 0.0F, false));

		cube_r18 = new ModelRenderer(this);
		cube_r18.setRotationPoint(1.8F, -1.9771F, -14.49F);
		bone2.addChild(cube_r18);
		setRotationAngle(cube_r18, 0.0F, 0.0F, -0.3927F);
		cube_r18.cubeList.add(new ModelBox(cube_r18, 97, 1, -2.32F, -0.8F, -0.38F, 3, 1, 1, 0.0F, false));

		cube_r19 = new ModelRenderer(this);
		cube_r19.setRotationPoint(-1.8F, -1.9771F, -14.49F);
		bone2.addChild(cube_r19);
		setRotationAngle(cube_r19, 0.0F, 0.0F, 0.3927F);
		cube_r19.cubeList.add(new ModelBox(cube_r19, 97, 1, -1.32F, -0.8F, -0.38F, 3, 1, 1, 0.02F, true));

		cube_r20 = new ModelRenderer(this);
		cube_r20.setRotationPoint(-8.46F, -6.48F, -6.48F);
		bone2.addChild(cube_r20);
		setRotationAngle(cube_r20, 0.7854F, 0.0F, -0.0873F);
		cube_r20.cubeList.add(new ModelBox(cube_r20, 61, 61, -1.8F, -2.43F, -8.37F, 3, 2, 10, 0.0F, false));

		cube_r21 = new ModelRenderer(this);
		cube_r21.setRotationPoint(-8.3F, -4.3471F, -6.48F);
		bone2.addChild(cube_r21);
		setRotationAngle(cube_r21, 0.7854F, 0.0F, 0.0F);
		cube_r21.cubeList.add(new ModelBox(cube_r21, 0, 86, 0.36F, -5.88F, -5.76F, 0, 11, 11, 0.0F, true));
		cube_r21.cubeList.add(new ModelBox(cube_r21, 0, 86, 16.24F, -5.88F, -5.76F, 0, 11, 11, 0.0F, false));
		cube_r21.cubeList.add(new ModelBox(cube_r21, 0, 86, 8.24F, -5.88F, -5.76F, 0, 11, 11, 0.0F, false));
		cube_r21.cubeList.add(new ModelBox(cube_r21, 47, 53, 6.66F, -3.88F, -5.76F, 3, 9, 9, 0.0F, false));
		cube_r21.cubeList.add(new ModelBox(cube_r21, 52, 37, -0.34F, -2.88F, -5.76F, 17, 8, 8, 0.0F, false));

		cube_r22 = new ModelRenderer(this);
		cube_r22.setRotationPoint(-8.28F, -0.9271F, -11.88F);
		bone2.addChild(cube_r22);
		setRotationAngle(cube_r22, -0.0437F, -0.0019F, 0.0436F);
		cube_r22.cubeList.add(new ModelBox(cube_r22, 0, 73, -2.52F, -1.8F, -2.52F, 5, 3, 5, 0.0F, false));

		bone3 = new ModelRenderer(this);
		bone3.setRotationPoint(12.2996F, -1.0434F, -11.9269F);
		bone2.addChild(bone3);
		

		cube_r23 = new ModelRenderer(this);
		cube_r23.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone3.addChild(cube_r23);
		setRotationAngle(cube_r23, 1.5271F, 0.0019F, -0.0436F);
		cube_r23.cubeList.add(new ModelBox(cube_r23, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, false));

		cube_r24 = new ModelRenderer(this);
		cube_r24.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone3.addChild(cube_r24);
		setRotationAngle(cube_r24, -0.0437F, 0.0019F, -0.0436F);
		cube_r24.cubeList.add(new ModelBox(cube_r24, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, false));

		bone9 = new ModelRenderer(this);
		bone9.setRotationPoint(8.2996F, -1.0434F, -15.9269F);
		bone2.addChild(bone9);
		setRotationAngle(bone9, 0.0F, 1.5708F, 0.0F);
		

		cube_r25 = new ModelRenderer(this);
		cube_r25.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone9.addChild(cube_r25);
		setRotationAngle(cube_r25, 1.5271F, 0.0019F, -0.0436F);
		cube_r25.cubeList.add(new ModelBox(cube_r25, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, false));

		cube_r26 = new ModelRenderer(this);
		cube_r26.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone9.addChild(cube_r26);
		setRotationAngle(cube_r26, -0.0437F, 0.0019F, -0.0436F);
		cube_r26.cubeList.add(new ModelBox(cube_r26, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, false));

		bone10 = new ModelRenderer(this);
		bone10.setRotationPoint(-8.2996F, -1.0434F, -15.9269F);
		bone2.addChild(bone10);
		setRotationAngle(bone10, 0.0F, -1.5708F, 0.0F);
		

		cube_r27 = new ModelRenderer(this);
		cube_r27.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone10.addChild(cube_r27);
		setRotationAngle(cube_r27, 1.5271F, -0.0019F, 0.0436F);
		cube_r27.cubeList.add(new ModelBox(cube_r27, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));

		cube_r28 = new ModelRenderer(this);
		cube_r28.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone10.addChild(cube_r28);
		setRotationAngle(cube_r28, -0.0437F, -0.0019F, 0.0436F);
		cube_r28.cubeList.add(new ModelBox(cube_r28, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));

		bone11 = new ModelRenderer(this);
		bone11.setRotationPoint(-8.2996F, -1.0434F, 2.9669F);
		bone2.addChild(bone11);
		setRotationAngle(bone11, 0.0F, 1.5708F, 0.0F);
		

		cube_r29 = new ModelRenderer(this);
		cube_r29.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone11.addChild(cube_r29);
		setRotationAngle(cube_r29, -1.5271F, 0.0019F, 0.0436F);
		cube_r29.cubeList.add(new ModelBox(cube_r29, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));

		cube_r30 = new ModelRenderer(this);
		cube_r30.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone11.addChild(cube_r30);
		setRotationAngle(cube_r30, 0.0437F, 0.0019F, 0.0436F);
		cube_r30.cubeList.add(new ModelBox(cube_r30, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));

		bone12 = new ModelRenderer(this);
		bone12.setRotationPoint(8.2004F, -1.0434F, 2.9669F);
		bone2.addChild(bone12);
		setRotationAngle(bone12, 0.0F, 1.5708F, 0.0F);
		

		cube_r31 = new ModelRenderer(this);
		cube_r31.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone12.addChild(cube_r31);
		setRotationAngle(cube_r31, -1.5271F, 0.0019F, 0.0436F);
		cube_r31.cubeList.add(new ModelBox(cube_r31, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));

		cube_r32 = new ModelRenderer(this);
		cube_r32.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone12.addChild(cube_r32);
		setRotationAngle(cube_r32, 0.0437F, 0.0019F, 0.0436F);
		cube_r32.cubeList.add(new ModelBox(cube_r32, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));

		bone8 = new ModelRenderer(this);
		bone8.setRotationPoint(-12.2996F, -1.0434F, -11.9269F);
		bone2.addChild(bone8);
		

		cube_r33 = new ModelRenderer(this);
		cube_r33.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone8.addChild(cube_r33);
		setRotationAngle(cube_r33, 1.5271F, -0.0019F, 0.0436F);
		cube_r33.cubeList.add(new ModelBox(cube_r33, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));

		cube_r34 = new ModelRenderer(this);
		cube_r34.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone8.addChild(cube_r34);
		setRotationAngle(cube_r34, -0.0437F, -0.0019F, 0.0436F);
		cube_r34.cubeList.add(new ModelBox(cube_r34, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));

		bone4 = new ModelRenderer(this);
		bone4.setRotationPoint(12.2996F, -1.0434F, -0.9269F);
		bone2.addChild(bone4);
		

		cube_r35 = new ModelRenderer(this);
		cube_r35.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone4.addChild(cube_r35);
		setRotationAngle(cube_r35, 1.5271F, 0.0019F, -0.0436F);
		cube_r35.cubeList.add(new ModelBox(cube_r35, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, false));

		cube_r36 = new ModelRenderer(this);
		cube_r36.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone4.addChild(cube_r36);
		setRotationAngle(cube_r36, -0.0437F, 0.0019F, -0.0436F);
		cube_r36.cubeList.add(new ModelBox(cube_r36, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, false));

		bone7 = new ModelRenderer(this);
		bone7.setRotationPoint(-12.2996F, -1.0434F, -0.9269F);
		bone2.addChild(bone7);
		

		cube_r37 = new ModelRenderer(this);
		cube_r37.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone7.addChild(cube_r37);
		setRotationAngle(cube_r37, 1.5271F, -0.0019F, 0.0436F);
		cube_r37.cubeList.add(new ModelBox(cube_r37, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));

		cube_r38 = new ModelRenderer(this);
		cube_r38.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone7.addChild(cube_r38);
		setRotationAngle(cube_r38, -0.0437F, -0.0019F, 0.0436F);
		cube_r38.cubeList.add(new ModelBox(cube_r38, 110, 16, -1.5F, -1.5F, 0.0F, 3, 3, 0, 0.0F, true));
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		root.render(f5);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}
}
