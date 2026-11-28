package com.paytm.android.chat.viewmodels;

import android.net.Uri;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final ChatLaunchOption aXYSYCVY;
        public final p672w2.U080F eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p672w2.U080F channel, ChatLaunchOption chatLaunchOption) {
            super(null);
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.eszJ2B0a = channel;
            this.aXYSYCVY = chatLaunchOption;
        }

        public final ChatLaunchOption aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final p672w2.U080F eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends MY3jR {
        public final MobileNumberChatPayeeUser eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(MobileNumberChatPayeeUser mobileNumberChatPayeeUser) {
            super(null);
            Intrinsics.checkNotNullParameter(mobileNumberChatPayeeUser, "mobileNumberChatPayeeUser");
            this.eszJ2B0a = mobileNumberChatPayeeUser;
        }

        public final MobileNumberChatPayeeUser eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends MY3jR {
        public static final GU39Hcg eszJ2B0a = new GU39Hcg();

        public GU39Hcg() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends MY3jR {
        public final com.paytm.android.chat.GMtmhHQ eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(com.paytm.android.chat.GMtmhHQ localizedMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(localizedMessage, "localizedMessage");
            this.eszJ2B0a = localizedMessage;
        }

        public final com.paytm.android.chat.GMtmhHQ eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends MY3jR {
        public final String aXYSYCVY;
        public final MTSDKReceiverDetail eLbhX59K;
        public final String eszJ2B0a;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String source, String id2, MTSDKReceiverDetail transferReceiverDetail, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(transferReceiverDetail, "transferReceiverDetail");
            this.eszJ2B0a = source;
            this.aXYSYCVY = id2;
            this.eLbhX59K = transferReceiverDetail;
            this.zDWsfFRp = str;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public final MTSDKReceiverDetail zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends MY3jR {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String sbId) {
            super(null);
            Intrinsics.checkNotNullParameter(sbId, "sbId");
            this.eszJ2B0a = sbId;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String source, String str, String errorType, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.eszJ2B0a = source;
            this.aXYSYCVY = str;
            this.eLbhX59K = errorType;
            this.zDWsfFRp = str2;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1048MY3jR extends MY3jR {
        public static final C1048MY3jR eszJ2B0a = new C1048MY3jR();

        public C1048MY3jR() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends MY3jR {
        public final Uri aXYSYCVY;
        public final String eszJ2B0a;

        public N1vNRFSd(String str, Uri uri) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = uri;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final Uri eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        public final com.paytm.android.chat.managers.channel.MY3jR.LNd998w eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(com.paytm.android.chat.managers.channel.MY3jR.LNd998w fallBackNavigation) {
            super(null);
            Intrinsics.checkNotNullParameter(fallBackNavigation, "fallBackNavigation");
            this.eszJ2B0a = fallBackNavigation;
        }

        public final com.paytm.android.chat.managers.channel.MY3jR.LNd998w eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends MY3jR {
        public final p672w2.U080F eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(p672w2.U080F channel) {
            super(null);
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.eszJ2B0a = channel;
        }

        public final p672w2.U080F eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final boolean eszJ2B0a;
        public final String zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(boolean z10, String source, String id2, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(id2, "id");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = source;
            this.eLbhX59K = id2;
            this.zDWsfFRp = str;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
