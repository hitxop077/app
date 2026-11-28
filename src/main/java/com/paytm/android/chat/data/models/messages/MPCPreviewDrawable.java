package com.paytm.android.chat.data.models.messages;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/android/chat/data/models/messages/MPCPreviewDrawable;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "MY3jR", "PHOTO", "RUPEE", "FAIL", "CONTACT", "AUDIO", "FILE", "NONE", "PENDING", com.paytm.android.chat.bean.jsonbean.VVpVRy.UPI_STATUS_UPI_REQUESTED, "LOCAL", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum MPCPreviewDrawable {
    PHOTO,
    RUPEE,
    FAIL,
    CONTACT,
    AUDIO,
    FILE,
    NONE,
    PENDING,
    UPI_REQUESTED,
    LOCAL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.paytm.android.chat.data.models.messages.MPCPreviewDrawable$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.android.chat.data.models.messages.MPCPreviewDrawable$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0946MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[MPCPreviewDrawable.values().length];
                try {
                    iArr[MPCPreviewDrawable.PHOTO.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MPCPreviewDrawable.RUPEE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MPCPreviewDrawable.FAIL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MPCPreviewDrawable.CONTACT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[MPCPreviewDrawable.AUDIO.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[MPCPreviewDrawable.FILE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[MPCPreviewDrawable.NONE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[MPCPreviewDrawable.PENDING.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[MPCPreviewDrawable.UPI_REQUESTED.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[MPCPreviewDrawable.LOCAL.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final MPCPreviewDrawable aXYSYCVY(String str) {
            if (str == null) {
                return null;
            }
            switch (str.hashCode()) {
                case -2064551587:
                    if (str.equals(com.paytm.android.chat.bean.jsonbean.VVpVRy.UPI_STATUS_UPI_REQUESTED)) {
                        return MPCPreviewDrawable.UPI_REQUESTED;
                    }
                    return null;
                case 2150174:
                    if (str.equals("FAIL")) {
                        return MPCPreviewDrawable.FAIL;
                    }
                    return null;
                case 2157948:
                    if (str.equals("FILE")) {
                        return MPCPreviewDrawable.FILE;
                    }
                    return null;
                case 2402104:
                    if (str.equals("NONE")) {
                        return MPCPreviewDrawable.NONE;
                    }
                    return null;
                case 35394935:
                    if (str.equals("PENDING")) {
                        return MPCPreviewDrawable.PENDING;
                    }
                    return null;
                case 62628790:
                    if (str.equals("AUDIO")) {
                        return MPCPreviewDrawable.AUDIO;
                    }
                    return null;
                case 72607563:
                    if (str.equals("LOCAL")) {
                        return MPCPreviewDrawable.LOCAL;
                    }
                    return null;
                case 76105234:
                    if (str.equals("PHOTO")) {
                        return MPCPreviewDrawable.PHOTO;
                    }
                    return null;
                case 78340045:
                    if (str.equals("RUPEE")) {
                        return MPCPreviewDrawable.RUPEE;
                    }
                    return null;
                case 1669509120:
                    if (str.equals("CONTACT")) {
                        return MPCPreviewDrawable.CONTACT;
                    }
                    return null;
                default:
                    return null;
            }
        }

        public final String eszJ2B0a(MPCPreviewDrawable mPCPreviewDrawable) {
            switch (mPCPreviewDrawable == null ? -1 : C0946MY3jR.eszJ2B0a[mPCPreviewDrawable.ordinal()]) {
                case 1:
                    return "PHOTO";
                case 2:
                    return "RUPEE";
                case 3:
                    return "FAIL";
                case 4:
                    return "CONTACT";
                case 5:
                    return "AUDIO";
                case 6:
                    return "FILE";
                case 7:
                    return "NONE";
                case 8:
                    return "PENDING";
                case 9:
                    return com.paytm.android.chat.bean.jsonbean.VVpVRy.UPI_STATUS_UPI_REQUESTED;
                case 10:
                    return "LOCAL";
                default:
                    return null;
            }
        }

        public Companion() {
        }
    }

    public static EnumEntries<MPCPreviewDrawable> getEntries() {
        return $ENTRIES;
    }
}
