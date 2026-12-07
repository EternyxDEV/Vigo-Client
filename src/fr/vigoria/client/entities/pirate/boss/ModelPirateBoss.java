package fr.vigoria.client.entities.pirate.boss;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelPirateBoss extends ModelBase {

	private final ModelRenderer rightArm;
	private final ModelRenderer cube_r1;
	private final ModelRenderer cube_r2;
	private final ModelRenderer cube_r3;
	private final ModelRenderer cube_r4;
	private final ModelRenderer leftArm;
	private final ModelRenderer cube_r5;
	private final ModelRenderer cube_r6;
	private final ModelRenderer cube_r7;
	private final ModelRenderer cube_r8;
	private final ModelRenderer cube_r9;
	private final ModelRenderer cube_r10;
	private final ModelRenderer cube_r11;
	private final ModelRenderer cube_r12;
	private final ModelRenderer leftLeg;
	private final ModelRenderer cube_r13;
	private final ModelRenderer cube_r14;
	private final ModelRenderer cube_r15;
	private final ModelRenderer cube_r16;
	private final ModelRenderer rightLeg;
	private final ModelRenderer cube_r17;
	private final ModelRenderer cube_r18;
	private final ModelRenderer cube_r19;
	private final ModelRenderer bone;
	private final ModelRenderer cube_r20;
	private final ModelRenderer cube_r21;
	private final ModelRenderer cube_r22;
	private final ModelRenderer head;
	private final ModelRenderer cube_r23;
	private final ModelRenderer cube_r24;
	private final ModelRenderer bullets;
	private final ModelRenderer cube_r25;
	private final ModelRenderer cube_r26;
	private final ModelRenderer cube_r27;
	private final ModelRenderer cube_r28;
	private final ModelRenderer cube_r29;
	private final ModelRenderer cube_r30;
	private final ModelRenderer cube_r31;
	private final ModelRenderer cube_r32;
	private final ModelRenderer cube_r33;
	private final ModelRenderer cube_r34;
	private final ModelRenderer cube_r35;
	private final ModelRenderer cube_r36;
	private final ModelRenderer cube_r37;
	private final ModelRenderer cube_r38;
	private final ModelRenderer cube_r39;
	private final ModelRenderer cube_r40;
	private final ModelRenderer cube_r41;
	private final ModelRenderer cube_r42;
	private final ModelRenderer cube_r43;
	private final ModelRenderer cube_r44;
	private final ModelRenderer cube_r45;
	private final ModelRenderer bb_main;
	private final ModelRenderer cube_r46;
	private final ModelRenderer cube_r47;
	private final ModelRenderer cube_r48;

	public ModelPirateBoss() {
		textureWidth = 256;
		textureHeight = 256;

		rightArm = new ModelRenderer(this);
		rightArm.setRotationPoint(16.775F, -22.4023F, 8.8414F);


		cube_r1 = new ModelRenderer(this);
		cube_r1.setRotationPoint(0.0F, 0.0F, 0.0F);
		rightArm.addChild(cube_r1);
		setRotationAngle(cube_r1, 0.2286F, 0.1768F, -0.6472F);
		cube_r1.cubeList.add(new ModelBox(cube_r1, 99, 99, -5.5F, -8.0F, -7.5F, 11, 15, 15, 0.0F, false));

		cube_r2 = new ModelRenderer(this);
		cube_r2.setRotationPoint(7.8606F, 11.0296F, 1.8179F);
		rightArm.addChild(cube_r2);
		setRotationAngle(cube_r2, 0.1689F, 0.1006F, -0.5325F);
		cube_r2.cubeList.add(new ModelBox(cube_r2, 132, 153, -4.0F, -7.5F, -5.5F, 8, 15, 11, 0.0F, false));

		cube_r3 = new ModelRenderer(this);
		cube_r3.setRotationPoint(0.075F, 14.2981F, 4.0739F);
		rightArm.addChild(cube_r3);
		setRotationAngle(cube_r3, 0.162F, -0.1114F, 0.5974F);
		cube_r3.cubeList.add(new ModelBox(cube_r3, 27, 169, 4.8F, -8.0F, -6.525F, 8, 10, 10, 0.0F, false));

		cube_r4 = new ModelRenderer(this);
		cube_r4.setRotationPoint(0.075F, 14.2981F, 4.0739F);
		rightArm.addChild(cube_r4);
		setRotationAngle(cube_r4, 0.1689F, -0.1006F, 0.5325F);
		cube_r4.cubeList.add(new ModelBox(cube_r4, 84, 129, 4.375F, 1.9F, -9.075F, 10, 9, 14, 0.0F, false));

		leftArm = new ModelRenderer(this);
		leftArm.setRotationPoint(-16.775F, -22.4023F, 8.8414F);


		cube_r5 = new ModelRenderer(this);
		cube_r5.setRotationPoint(0.0F, 0.0F, 0.0F);
		leftArm.addChild(cube_r5);
		setRotationAngle(cube_r5, 0.2286F, -0.1768F, 0.6472F);
		cube_r5.cubeList.add(new ModelBox(cube_r5, 62, 84, -5.5F, -8.0F, -7.5F, 11, 15, 15, 0.0F, false));

		cube_r6 = new ModelRenderer(this);
		cube_r6.setRotationPoint(-4.463F, 14.3935F, 2.4224F);
		leftArm.addChild(cube_r6);
		setRotationAngle(cube_r6, -0.154F, -0.1006F, 0.2271F);
		cube_r6.cubeList.add(new ModelBox(cube_r6, 94, 152, -5.1008F, -10.4533F, -7.175F, 8, 15, 11, 0.0F, false));

		cube_r7 = new ModelRenderer(this);
		cube_r7.setRotationPoint(-5.6831F, 23.0132F, -4.0649F);
		leftArm.addChild(cube_r7);
		setRotationAngle(cube_r7, -0.0411F, -0.035F, 0.206F);
		cube_r7.cubeList.add(new ModelBox(cube_r7, 72, 0, -5.6981F, -4.3851F, -0.5223F, 9, 7, 9, 0.0F, false));

		cube_r8 = new ModelRenderer(this);
		cube_r8.setRotationPoint(-6.5581F, 23.7882F, -5.0649F);
		leftArm.addChild(cube_r8);
		setRotationAngle(cube_r8, 0.1916F, -0.1371F, 0.1581F);
		cube_r8.cubeList.add(new ModelBox(cube_r8, 177, 147, -2.9609F, -1.2148F, 2.6101F, 5, 7, 4, 0.0F, false));

		cube_r9 = new ModelRenderer(this);
		cube_r9.setRotationPoint(-7.4261F, 24.4326F, -5.5241F);
		leftArm.addChild(cube_r9);
		setRotationAngle(cube_r9, -0.4996F, -0.1552F, 0.1705F);
		cube_r9.cubeList.add(new ModelBox(cube_r9, 54, 169, -1.4859F, -0.5833F, 4.7648F, 4, 6, 4, 0.0F, false));

		cube_r10 = new ModelRenderer(this);
		cube_r10.setRotationPoint(-8.9831F, 23.4132F, -6.7649F);
		leftArm.addChild(cube_r10);
		setRotationAngle(cube_r10, -1.2208F, -0.1806F, 0.1057F);
		cube_r10.cubeList.add(new ModelBox(cube_r10, 164, 0, 0.5515F, -2.3852F, 6.3137F, 3, 6, 4, 0.0F, false));

		cube_r11 = new ModelRenderer(this);
		cube_r11.setRotationPoint(-8.5581F, 23.4132F, -6.7649F);
		leftArm.addChild(cube_r11);
		setRotationAngle(cube_r11, -2.2113F, -0.1806F, 0.1057F);
		cube_r11.cubeList.add(new ModelBox(cube_r11, 66, 50, 0.7185F, -6.6779F, 4.5876F, 2, 4, 4, 0.0F, false));

		cube_r12 = new ModelRenderer(this);
		cube_r12.setRotationPoint(-9.1581F, 23.4132F, -6.7649F);
		leftArm.addChild(cube_r12);
		setRotationAngle(cube_r12, -2.8614F, -0.1806F, 0.1057F);
		cube_r12.cubeList.add(new ModelBox(cube_r12, 0, 11, 1.7185F, -7.3296F, 1.2149F, 1, 4, 4, 0.0F, false));

		leftLeg = new ModelRenderer(this);
		leftLeg.setRotationPoint(-6.575F, 0.1363F, 11.2613F);


		cube_r13 = new ModelRenderer(this);
		cube_r13.setRotationPoint(0.0F, 0.0F, 0.0F);
		leftLeg.addChild(cube_r13);
		setRotationAngle(cube_r13, -0.1876F, 0.2182F, 0.0F);
		cube_r13.cubeList.add(new ModelBox(cube_r13, 0, 132, -4.5F, -6.0F, -6.0F, 10, 12, 13, 0.0F, false));

		cube_r14 = new ModelRenderer(this);
		cube_r14.setRotationPoint(0.5F, 11.7079F, -0.1465F);
		leftLeg.addChild(cube_r14);
		setRotationAngle(cube_r14, 0.1614F, 0.2182F, 0.0F);
		cube_r14.cubeList.add(new ModelBox(cube_r14, 0, 157, -4.0F, -6.825F, -5.325F, 8, 12, 11, 0.0F, false));

		cube_r15 = new ModelRenderer(this);
		cube_r15.setRotationPoint(0.6961F, 13.5873F, 0.7381F);
		leftLeg.addChild(cube_r15);
		setRotationAngle(cube_r15, -0.0698F, 0.2182F, 0.0F);
		cube_r15.cubeList.add(new ModelBox(cube_r15, 132, 8, -4.475F, 1.925F, -7.325F, 9, 6, 14, 0.0F, false));

		cube_r16 = new ModelRenderer(this);
		cube_r16.setRotationPoint(0.5F, 11.7079F, -0.1465F);
		leftLeg.addChild(cube_r16);
		setRotationAngle(cube_r16, 0.0F, 0.2182F, 0.0F);
		cube_r16.cubeList.add(new ModelBox(cube_r16, 92, 0, -5.5F, 5.675F, -8.325F, 11, 6, 16, 0.0F, false));

		rightLeg = new ModelRenderer(this);
		rightLeg.setRotationPoint(6.5527F, 9.8744F, 11.1546F);


		cube_r17 = new ModelRenderer(this);
		cube_r17.setRotationPoint(0.0F, 0.0F, 0.0F);
		rightLeg.addChild(cube_r17);
		setRotationAngle(cube_r17, -0.1876F, -0.144F, -0.0436F);
		cube_r17.cubeList.add(new ModelBox(cube_r17, 52, 114, -5.0158F, -15.5664F, -7.8207F, 10, 12, 13, 0.0F, false));

		cube_r18 = new ModelRenderer(this);
		cube_r18.setRotationPoint(0.2384F, 3.899F, -1.1976F);
		rightLeg.addChild(cube_r18);
		setRotationAngle(cube_r18, 0.1614F, -0.144F, 0.0262F);
		cube_r18.cubeList.add(new ModelBox(cube_r18, 160, 83, -4.05F, -8.68F, -4.6723F, 8, 6, 11, 0.0F, false));

		cube_r19 = new ModelRenderer(this);
		cube_r19.setRotationPoint(0.2384F, 3.899F, -1.1976F);
		rightLeg.addChild(cube_r19);
		setRotationAngle(cube_r19, 0.0F, -0.144F, 0.0262F);
		cube_r19.cubeList.add(new ModelBox(cube_r19, 151, 108, -5.05F, -4.2608F, -5.9789F, 10, 6, 12, 0.0F, false));
		cube_r19.cubeList.add(new ModelBox(cube_r19, 99, 84, -2.95F, 1.7392F, -3.4039F, 6, 8, 7, 0.0F, false));

		bone = new ModelRenderer(this);
		bone.setRotationPoint(15.6528F, -3.8989F, 6.15F);
		setRotationAngle(bone, 0.1134F, 0.0F, 0.0F);


		cube_r20 = new ModelRenderer(this);
		cube_r20.setRotationPoint(0.0722F, 0.0266F, -1.0F);
		bone.addChild(cube_r20);
		setRotationAngle(cube_r20, 0.0F, 0.0F, -1.2174F);
		cube_r20.cubeList.add(new ModelBox(cube_r20, 156, 62, -3.4459F, -4.0047F, 1.0047F, 4, 6, 15, 1.0F, false));
		cube_r20.cubeList.add(new ModelBox(cube_r20, 156, 126, 3.6406F, -4.0047F, 1.0047F, 4, 6, 15, 1.0F, false));
		cube_r20.cubeList.add(new ModelBox(cube_r20, 132, 129, -3.4459F, -4.0047F, -14.9953F, 3, 6, 18, 0.0F, false));
		cube_r20.cubeList.add(new ModelBox(cube_r20, 128, 32, 3.6406F, -4.0047F, -14.9953F, 4, 6, 18, 0.0F, false));

		cube_r21 = new ModelRenderer(this);
		cube_r21.setRotationPoint(0.0722F, 0.0266F, -1.0F);
		bone.addChild(cube_r21);
		setRotationAngle(cube_r21, 0.0F, 0.0F, -0.0393F);
		cube_r21.cubeList.add(new ModelBox(cube_r21, 65, 169, 1.7673F, -6.2955F, 1.0047F, 3, 6, 15, 1.0F, false));
		cube_r21.cubeList.add(new ModelBox(cube_r21, 155, 164, -5.0186F, -4.3489F, 1.0047F, 4, 6, 15, 1.0F, false));
		cube_r21.cubeList.add(new ModelBox(cube_r21, 136, 84, 1.7673F, -6.2955F, -14.9953F, 3, 6, 18, 0.0F, false));
		cube_r21.cubeList.add(new ModelBox(cube_r21, 52, 145, -5.0186F, -4.3489F, -14.9953F, 3, 6, 18, 0.0F, false));

		cube_r22 = new ModelRenderer(this);
		cube_r22.setRotationPoint(0.0722F, 0.0266F, -1.0F);
		bone.addChild(cube_r22);
		setRotationAngle(cube_r22, 0.0F, 0.0F, -2.3955F);
		cube_r22.cubeList.add(new ModelBox(cube_r22, 176, 34, -3.1621F, -2.4201F, 1.0047F, 3, 6, 15, 1.0F, false));
		cube_r22.cubeList.add(new ModelBox(cube_r22, 163, 13, 2.6238F, -0.4735F, 1.0047F, 4, 6, 15, 1.0F, false));
		cube_r22.cubeList.add(new ModelBox(cube_r22, 154, 38, -3.1621F, -2.4201F, -14.9953F, 2, 6, 18, 0.0F, false));
		cube_r22.cubeList.add(new ModelBox(cube_r22, 28, 139, 3.6238F, -0.4735F, -14.9953F, 3, 6, 18, 0.0F, false));

		head = new ModelRenderer(this);
		head.setRotationPoint(0.0F, -30.2269F, -5.8055F);


		cube_r23 = new ModelRenderer(this);
		cube_r23.setRotationPoint(0.0F, 0.0F, 0.0F);
		head.addChild(cube_r23);
		setRotationAngle(cube_r23, 0.2836F, 0.0F, 0.0F);
		cube_r23.cubeList.add(new ModelBox(cube_r23, 0, 52, -3.5F, -1.3236F, -3.3163F, 7, 1, 2, 0.0F, false));
		cube_r23.cubeList.add(new ModelBox(cube_r23, 84, 50, -2.0F, 0.9264F, -3.3163F, 4, 6, 2, 0.0F, false));
		cube_r23.cubeList.add(new ModelBox(cube_r23, 0, 106, -6.5F, -9.7308F, -2.5043F, 13, 13, 13, 0.0F, false));

		cube_r24 = new ModelRenderer(this);
		cube_r24.setRotationPoint(0.5F, -9.0231F, -5.9445F);
		head.addChild(cube_r24);
		setRotationAngle(cube_r24, 0.2243F, -0.0342F, 0.1489F);
		cube_r24.cubeList.add(new ModelBox(cube_r24, 0, 79, -6.775F, -3.0F, 0.0F, 15, 11, 15, 0.0F, false));

		bullets = new ModelRenderer(this);
		bullets.setRotationPoint(7.175F, -2.35F, 21.425F);


		cube_r25 = new ModelRenderer(this);
		cube_r25.setRotationPoint(-12.0F, -0.975F, -20.725F);
		bullets.addChild(cube_r25);
		setRotationAngle(cube_r25, 0.1614F, -0.502F, -0.9751F);
		cube_r25.cubeList.add(new ModelBox(cube_r25, 165, 185, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));
		cube_r25.cubeList.add(new ModelBox(cube_r25, 76, 152, -3.0F, -2.5F, -3.0F, 6, 5, 6, 0.0F, false));

		cube_r26 = new ModelRenderer(this);
		cube_r26.setRotationPoint(-12.0F, -0.975F, -20.725F);
		bullets.addChild(cube_r26);
		setRotationAngle(cube_r26, -1.0633F, 0.1414F, -2.4677F);
		cube_r26.cubeList.add(new ModelBox(cube_r26, 183, 100, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r27 = new ModelRenderer(this);
		cube_r27.setRotationPoint(-12.0F, -0.975F, -20.725F);
		bullets.addChild(cube_r27);
		setRotationAngle(cube_r27, 0.5075F, 0.1414F, -2.4677F);
		cube_r27.cubeList.add(new ModelBox(cube_r27, 149, 185, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r28 = new ModelRenderer(this);
		cube_r28.setRotationPoint(-1.575F, -0.8F, -20.725F);
		bullets.addChild(cube_r28);
		setRotationAngle(cube_r28, 0.7811F, -0.3958F, -1.8411F);
		cube_r28.cubeList.add(new ModelBox(cube_r28, 0, 180, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));
		cube_r28.cubeList.add(new ModelBox(cube_r28, 136, 56, -3.0F, -2.5F, -3.0F, 6, 5, 6, 0.0F, false));

		cube_r29 = new ModelRenderer(this);
		cube_r29.setRotationPoint(-1.575F, -0.8F, -20.725F);
		bullets.addChild(cube_r29);
		setRotationAngle(cube_r29, -1.0389F, 0.707F, -3.0468F);
		cube_r29.cubeList.add(new ModelBox(cube_r29, 179, 126, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r30 = new ModelRenderer(this);
		cube_r30.setRotationPoint(-1.575F, -0.8F, -20.725F);
		bullets.addChild(cube_r30);
		setRotationAngle(cube_r30, 0.5319F, 0.707F, -3.0468F);
		cube_r30.cubeList.add(new ModelBox(cube_r30, 133, 179, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r31 = new ModelRenderer(this);
		cube_r31.setRotationPoint(-20.25F, 0.9F, -17.65F);
		bullets.addChild(cube_r31);
		setRotationAngle(cube_r31, -1.3661F, 0.0003F, -1.996F);
		cube_r31.cubeList.add(new ModelBox(cube_r31, 181, 185, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r32 = new ModelRenderer(this);
		cube_r32.setRotationPoint(-20.25F, 0.9F, -17.65F);
		bullets.addChild(cube_r32);
		setRotationAngle(cube_r32, 0.0003F, -0.2047F, -0.4252F);
		cube_r32.cubeList.add(new ModelBox(cube_r32, 159, 153, -3.0F, -2.5F, -3.0F, 6, 5, 6, 0.0F, false));
		cube_r32.cubeList.add(new ModelBox(cube_r32, 186, 11, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r33 = new ModelRenderer(this);
		cube_r33.setRotationPoint(-20.25F, 0.9F, -17.65F);
		bullets.addChild(cube_r33);
		setRotationAngle(cube_r33, 0.2047F, 0.0003F, -1.996F);
		cube_r33.cubeList.add(new ModelBox(cube_r33, 186, 0, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r34 = new ModelRenderer(this);
		cube_r34.setRotationPoint(-22.075F, 2.95F, -10.275F);
		bullets.addChild(cube_r34);
		setRotationAngle(cube_r34, 0.6352F, -0.2693F, -2.024F);
		cube_r34.cubeList.add(new ModelBox(cube_r34, 118, 129, -3.0F, -2.5F, -3.0F, 6, 5, 6, 0.0F, false));
		cube_r34.cubeList.add(new ModelBox(cube_r34, 179, 62, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r35 = new ModelRenderer(this);
		cube_r35.setRotationPoint(-22.075F, 2.95F, -10.275F);
		bullets.addChild(cube_r35);
		setRotationAngle(cube_r35, -1.2405F, 0.6089F, 2.882F);
		cube_r35.cubeList.add(new ModelBox(cube_r35, 117, 178, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r36 = new ModelRenderer(this);
		cube_r36.setRotationPoint(-20.8F, 3.05F, 0.0F);
		bullets.addChild(cube_r36);
		setRotationAngle(cube_r36, 0.8534F, 0.7913F, -2.7138F);
		cube_r36.cubeList.add(new ModelBox(cube_r36, 154, 34, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r37 = new ModelRenderer(this);
		cube_r37.setRotationPoint(-22.075F, 2.95F, -10.275F);
		bullets.addChild(cube_r37);
		setRotationAngle(cube_r37, 0.3303F, 0.6089F, 2.882F);
		cube_r37.cubeList.add(new ModelBox(cube_r37, 178, 164, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r38 = new ModelRenderer(this);
		cube_r38.setRotationPoint(-20.8F, 3.05F, 0.0F);
		bullets.addChild(cube_r38);
		setRotationAngle(cube_r38, 0.9946F, -0.5582F, -1.827F);
		cube_r38.cubeList.add(new ModelBox(cube_r38, 125, 84, -3.0F, -2.5F, -3.0F, 6, 5, 6, 0.0F, false));
		cube_r38.cubeList.add(new ModelBox(cube_r38, 101, 178, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r39 = new ModelRenderer(this);
		cube_r39.setRotationPoint(-20.8F, 3.05F, 0.0F);
		bullets.addChild(cube_r39);
		setRotationAngle(cube_r39, -0.7174F, 0.7913F, -2.7138F);
		cube_r39.cubeList.add(new ModelBox(cube_r39, 52, 139, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r40 = new ModelRenderer(this);
		cube_r40.setRotationPoint(-10.25F, 0.65F, 0.0F);
		bullets.addChild(cube_r40);
		setRotationAngle(cube_r40, 0.8534F, 0.7913F, -2.7138F);
		cube_r40.cubeList.add(new ModelBox(cube_r40, 130, 28, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r41 = new ModelRenderer(this);
		cube_r41.setRotationPoint(-10.25F, 0.65F, 0.0F);
		bullets.addChild(cube_r41);
		setRotationAngle(cube_r41, 0.9946F, -0.5582F, -1.827F);
		cube_r41.cubeList.add(new ModelBox(cube_r41, 136, 67, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));
		cube_r41.cubeList.add(new ModelBox(cube_r41, 39, 108, -3.0F, -2.5F, -3.0F, 6, 5, 6, 0.0F, false));

		cube_r42 = new ModelRenderer(this);
		cube_r42.setRotationPoint(0.0F, -1.025F, 0.0F);
		bullets.addChild(cube_r42);
		setRotationAngle(cube_r42, 0.8461F, 0.4811F, 2.6806F);
		cube_r42.cubeList.add(new ModelBox(cube_r42, 0, 41, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r43 = new ModelRenderer(this);
		cube_r43.setRotationPoint(0.0F, -1.025F, 0.0F);
		bullets.addChild(cube_r43);
		setRotationAngle(cube_r43, 0.6671F, -0.7257F, -2.5134F);
		cube_r43.cubeList.add(new ModelBox(cube_r43, 46, 79, -3.0F, -2.5F, -3.0F, 6, 5, 6, 0.0F, false));
		cube_r43.cubeList.add(new ModelBox(cube_r43, 0, 79, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r44 = new ModelRenderer(this);
		cube_r44.setRotationPoint(0.0F, -1.025F, 0.0F);
		bullets.addChild(cube_r44);
		setRotationAngle(cube_r44, -0.7247F, 0.4811F, 2.6806F);
		cube_r44.cubeList.add(new ModelBox(cube_r44, 0, 0, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		cube_r45 = new ModelRenderer(this);
		cube_r45.setRotationPoint(-10.25F, 0.65F, 0.0F);
		bullets.addChild(cube_r45);
		setRotationAngle(cube_r45, -0.7174F, 0.7913F, -2.7138F);
		cube_r45.cubeList.add(new ModelBox(cube_r45, 130, 0, -2.0F, -3.5F, -2.0F, 4, 7, 4, 0.0F, false));

		bb_main = new ModelRenderer(this);
		bb_main.setRotationPoint(0.0F, 24.0F, 0.0F);


		cube_r46 = new ModelRenderer(this);
		cube_r46.setRotationPoint(1.0F, -46.25F, 3.75F);
		bb_main.addChild(cube_r46);
		setRotationAngle(cube_r46, 0.288F, 0.0F, 0.0F);
		cube_r46.cubeList.add(new ModelBox(cube_r46, 0, 0, -14.0F, -8.4F, -5.575F, 26, 21, 20, 0.0F, false));
		cube_r46.cubeList.add(new ModelBox(cube_r46, 0, 41, -13.0F, -8.2F, -4.575F, 24, 20, 18, 0.0F, false));

		cube_r47 = new ModelRenderer(this);
		cube_r47.setRotationPoint(-1.95F, -28.75F, 14.0F);
		bb_main.addChild(cube_r47);
		setRotationAngle(cube_r47, -0.0043F, -0.0008F, -0.1789F);
		cube_r47.cubeList.add(new ModelBox(cube_r47, 64, 59, -11.35F, -4.25F, -12.5F, 26, 5, 20, 0.0F, false));

		cube_r48 = new ModelRenderer(this);
		cube_r48.setRotationPoint(1.0F, -32.3574F, 12.4802F);
		bb_main.addChild(cube_r48);
		setRotationAngle(cube_r48, 0.1833F, 0.0F, 0.0F);
		cube_r48.cubeList.add(new ModelBox(cube_r48, 76, 25, -10.5F, -6.75F, -9.0F, 19, 9, 16, 0.0F, false));
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		rightArm.render(f5);
		leftArm.render(f5);
		leftLeg.render(f5);
		rightLeg.render(f5);
		bone.render(f5);
		head.render(f5);
		bullets.render(f5);
		bb_main.render(f5);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}

	public void setRotationAngles(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_) {
		this.leftLeg.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F) * 1.4F * p_78087_2_ * 0.5F;
		this.rightLeg.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F + (float)Math.PI) * 1.4F * p_78087_2_ * 0.5F;
		this.leftLeg.rotateAngleY = 0.0F;
		this.rightLeg.rotateAngleY = 0.0F;
	}
}