package com.paytm.utility.permission;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import p497q7.Db8eU7XV;
import p497q7.ZnYtB8l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class GU39Hcg {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: com.paytm.utility.permission.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1244MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[VVpVRy.MY3jR.values().length];
                try {
                    iArr[VVpVRy.MY3jR.LOCATION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VVpVRy.MY3jR.FILE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[VVpVRy.MY3jR.IMAGE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[VVpVRy.MY3jR.CONTACTS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[VVpVRy.MY3jR.MICROPHONE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[VVpVRy.MY3jR.CAMERA.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[VVpVRy.MY3jR.VIDEO.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[VVpVRy.MY3jR.MOBILE_NETWORK.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[VVpVRy.MY3jR.AUDIO_FILE.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[VVpVRy.MY3jR.FILE_AND_LOCATION.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[VVpVRy.MY3jR.AUTH.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[VVpVRy.MY3jR.GROUPED.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[VVpVRy.MY3jR.SMS.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[VVpVRy.MY3jR.CALL.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[VVpVRy.MY3jR.PHONE_STATE.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[VVpVRy.MY3jR.BODY_SENSOR.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[VVpVRy.MY3jR.DEFAULT.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.paytm.utility.permission.MY3jR aXYSYCVY(Context context, List permissions, VVpVRy.MY3jR mY3jR, String verticalName) {
            String string;
            String string2;
            Integer numValueOf;
            String string3;
            String string4;
            Integer numValueOf2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            com.paytm.utility.permission.MY3jR mY3jR2 = new com.paytm.utility.permission.MY3jR();
            int i10 = Db8eU7XV.generic_permission_seek_title;
            Intrinsics.checkNotNullExpressionValue(context.getString(i10), "getString(...)");
            int i11 = Db8eU7XV.generic_permission_seek_description;
            Intrinsics.checkNotNullExpressionValue(context.getString(i11), "getString(...)");
            VVpVRy.AAnYcst aAnYcst = new VVpVRy.AAnYcst(context);
            switch (mY3jR == null ? -1 : C1244MY3jR.eszJ2B0a[mY3jR.ordinal()]) {
                case 1:
                    string = context.getString(Db8eU7XV.location_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.location_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_location);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string5 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String str = String.format(string5, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_location)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    aAnYcst.settingsText = str;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 2:
                    string = context.getString(Db8eU7XV.file_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.file_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_file);
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String string6 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String str2 = String.format(string6, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_file)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    aAnYcst.settingsText = str2;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 3:
                    string = context.getString(Db8eU7XV.gallery_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.gallery_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_images);
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String string7 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    String str3 = String.format(string7, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_image)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    aAnYcst.settingsText = str3;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 4:
                    string = context.getString(Db8eU7XV.contacts_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.contacts_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_contact);
                    StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                    String string8 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    String str4 = String.format(string8, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_read_contacts)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    aAnYcst.settingsText = str4;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 5:
                    string = context.getString(Db8eU7XV.microphone_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.microphone_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_microphone);
                    StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                    String string9 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    String str5 = String.format(string9, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_record_audio)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    aAnYcst.settingsText = str5;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 6:
                    string = context.getString(Db8eU7XV.camera_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.camera_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_camera);
                    StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                    String string10 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    String str6 = String.format(string10, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_camera)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    aAnYcst.settingsText = str6;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 7:
                    string = context.getString(Db8eU7XV.video_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.video_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_video);
                    StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                    String string11 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                    String str7 = String.format(string11, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_video)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                    aAnYcst.settingsText = str7;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 8:
                    string = context.getString(Db8eU7XV.network_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.network_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_network);
                    StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
                    String string12 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                    String str8 = String.format(string12, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_network)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    aAnYcst.settingsText = str8;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 9:
                    string = context.getString(Db8eU7XV.audio_file_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.audio_file_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_audio);
                    StringCompanionObject stringCompanionObject9 = StringCompanionObject.INSTANCE;
                    String string13 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                    String str9 = String.format(string13, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_audio_file)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                    aAnYcst.settingsText = str9;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 10:
                    string = context.getString(Db8eU7XV.files_and_location_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.files_and_location_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_shield);
                    StringCompanionObject stringCompanionObject10 = StringCompanionObject.INSTANCE;
                    String string14 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                    String str10 = String.format(string14, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_files_and_location)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                    aAnYcst.settingsText = str10;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 11:
                    return eszJ2B0a(context, permissions, mY3jR, verticalName);
                case 12:
                    return eLbhX59K(context, permissions, mY3jR);
                case 13:
                    string = context.getString(Db8eU7XV.sms_permission_seek_title);
                    string2 = context.getString(i11);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_shield);
                    StringCompanionObject stringCompanionObject11 = StringCompanionObject.INSTANCE;
                    String string15 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                    String str11 = String.format(string15, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_sms)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                    aAnYcst.settingsText = str11;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 14:
                    StringCompanionObject stringCompanionObject12 = StringCompanionObject.INSTANCE;
                    String string16 = context.getString(Db8eU7XV.grouped_permissions_seek_title);
                    Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                    string3 = String.format(string16, Arrays.copyOf(new Object[]{zDWsfFRp(context, permissions)}, 1));
                    Intrinsics.checkNotNullExpressionValue(string3, "format(...)");
                    string4 = context.getString(Db8eU7XV.call_permission_seek_description);
                    numValueOf2 = Integer.valueOf(ZnYtB8l.permission_shield);
                    String string17 = context.getString(Db8eU7XV.settings_dialog_message);
                    Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                    String str12 = String.format(string17, Arrays.copyOf(new Object[]{zDWsfFRp(context, permissions)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                    aAnYcst.settingsText = str12;
                    string = string3;
                    string2 = string4;
                    numValueOf = numValueOf2;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 15:
                    string = context.getString(Db8eU7XV.phone_state_permission_seek_title);
                    string2 = context.getString(Db8eU7XV.phone_state_permission_seek_description);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_shield);
                    StringCompanionObject stringCompanionObject13 = StringCompanionObject.INSTANCE;
                    String string18 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                    String str13 = String.format(string18, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_read_phone_state)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                    aAnYcst.settingsText = str13;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 16:
                    string = context.getString(Db8eU7XV.body_sensor_permission_seek_title);
                    string2 = context.getString(i11);
                    numValueOf = Integer.valueOf(ZnYtB8l.permission_shield);
                    StringCompanionObject stringCompanionObject14 = StringCompanionObject.INSTANCE;
                    String string19 = context.getString(Db8eU7XV.msg_permission);
                    Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                    String str14 = String.format(string19, Arrays.copyOf(new Object[]{context.getString(Db8eU7XV.permission_body_sensor)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                    aAnYcst.settingsText = str14;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                case 17:
                    string3 = context.getString(i10);
                    string4 = context.getString(i11);
                    numValueOf2 = Integer.valueOf(ZnYtB8l.permission_shield);
                    StringCompanionObject stringCompanionObject15 = StringCompanionObject.INSTANCE;
                    String string20 = context.getString(Db8eU7XV.settings_dialog_message);
                    Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                    String str15 = String.format(string20, Arrays.copyOf(new Object[]{zDWsfFRp(context, permissions)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                    aAnYcst.settingsText = str15;
                    string = string3;
                    string2 = string4;
                    numValueOf = numValueOf2;
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
                default:
                    string = context.getString(i10);
                    string2 = context.getString(i11);
                    numValueOf = Integer.valueOf(ZnYtB8l.ic_launcher);
                    mY3jR2.setSeekTitle(string);
                    mY3jR2.setSeekDescription(string2);
                    mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
                    mY3jR2.setSeekDrawableId(numValueOf);
                    mY3jR2.setOptions(aAnYcst);
                    mY3jR2.setConsentType(mY3jR);
                    return mY3jR2;
            }
        }

        public final com.paytm.utility.permission.MY3jR eLbhX59K(Context context, List list, VVpVRy.MY3jR mY3jR) {
            com.paytm.utility.permission.MY3jR mY3jR2 = new com.paytm.utility.permission.MY3jR();
            String string = context.getString(Db8eU7XV.grouped_permissions_seek_description);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Integer numValueOf = Integer.valueOf(ZnYtB8l.permission_shield);
            VVpVRy.AAnYcst aAnYcst = new VVpVRy.AAnYcst(context);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string2 = context.getString(Db8eU7XV.settings_dialog_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str = String.format(string2, Arrays.copyOf(new Object[]{GU39Hcg.eszJ2B0a.zDWsfFRp(context, list)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            aAnYcst.settingsText = str;
            String string3 = context.getString(Db8eU7XV.grouped_permissions_seek_title);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str2 = String.format(string3, Arrays.copyOf(new Object[]{zDWsfFRp(context, list)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            mY3jR2.setSeekTitle(str2);
            mY3jR2.setSeekDescription(string);
            mY3jR2.setSeekButtonText(context.getString(Db8eU7XV.permission_allow));
            mY3jR2.setSeekDrawableId(numValueOf);
            mY3jR2.setOptions(aAnYcst);
            mY3jR2.setConsentType(mY3jR);
            return mY3jR2;
        }

        public final com.paytm.utility.permission.MY3jR eszJ2B0a(Context context, List list, VVpVRy.MY3jR mY3jR, String str) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = context.getString(Db8eU7XV.grouped_permissions_seek_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{zDWsfFRp(context, list)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String string2 = context.getString(Db8eU7XV.auth_permissions_seek_description);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int i10 = ZnYtB8l.permission_shield;
            VVpVRy.AAnYcst aAnYcst = new VVpVRy.AAnYcst(context);
            String string3 = context.getString(Db8eU7XV.permission_auth_rationale);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{GU39Hcg.eszJ2B0a.zDWsfFRp(context, list)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            aAnYcst.settingsText = str3;
            com.paytm.utility.permission.MY3jR mY3jR2 = new com.paytm.utility.permission.MY3jR();
            mY3jR2.setSeekTitle(str2);
            mY3jR2.setSeekDescription(string2);
            mY3jR2.setSeekButtonText(context.getString(!Intrinsics.areEqual(str, Ac.RFQ3AA8.GTM_VERTICLE_OATH) ? Db8eU7XV.permission_allow : Db8eU7XV.permission_continue));
            mY3jR2.setSeekDrawableId(Integer.valueOf(i10));
            mY3jR2.setOptions(aAnYcst);
            mY3jR2.setConsentType(mY3jR);
            return mY3jR2;
        }

        public final String ivfTYNl(String str) {
            try {
                String lowerCase = ((String) StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null).get(2)).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return lowerCase;
            } catch (Exception e10) {
                e10.getMessage();
                return "";
            }
        }

        public final String zDWsfFRp(Context context, List list) {
            String str;
            String strIvfTYNl;
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (String str2 : list2) {
                Integer num = (Integer) VVpVRy.aXYSYCVY.get(str2);
                if (num == null || (strIvfTYNl = context.getString(num.intValue())) == null) {
                    strIvfTYNl = GU39Hcg.eszJ2B0a.ivfTYNl(str2);
                }
                arrayList.add(strIvfTYNl);
            }
            List listDistinct = CollectionsKt.distinct(arrayList);
            Iterator it2 = listDistinct.iterator();
            int i10 = 0;
            String str3 = "";
            while (it2.hasNext()) {
                int i11 = i10 + 1;
                String str4 = str3 + ((String) it2.next());
                if (i10 == CollectionsKt.getLastIndex(listDistinct)) {
                    str = "";
                } else if (i10 < CollectionsKt.getLastIndex(listDistinct) - 1) {
                    str = ", ";
                } else {
                    String string = context.getString(Db8eU7XV.permission_and);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    str = " " + lowerCase + " ";
                }
                str3 = str4 + str;
                i10 = i11;
            }
            return str3;
        }

        public MY3jR() {
        }
    }
}
