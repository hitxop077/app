package com.paytm.android.chat.data.models.messages;

import androidx.navigation.internal.BX.meAnPBps;
import com.paytm.android.chat.ui.components.message.MCUSO;
import com.paytm.android.chat.ui.components.message.ZnYtB8l;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements W7Cnq5 {
        public final boolean aXYSYCVY;
        public final String dUI84;
        public final long eLbhX59K;
        public final C2.RFQ3AA8 eszJ2B0a;
        public final long ivfTYNl;
        public final boolean jAM6dcNA;
        public final boolean mTWLV;
        public final boolean oZ7qYn;
        public final String osx7Pl0E;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final androidx.compose.ui.text.LNd998w rJCQt16;
        public final String rjljd6i;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public GU39Hcg(C2.RFQ3AA8 message, boolean z10, long j10, String senderId, long j11, String customType, String uniqueId, boolean z11, String messageId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, androidx.compose.ui.text.LNd998w description, boolean z13) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(description, "description");
            this.eszJ2B0a = message;
            this.aXYSYCVY = z10;
            this.eLbhX59K = j10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j11;
            this.osx7Pl0E = customType;
            this.dUI84 = uniqueId;
            this.oZ7qYn = z11;
            this.rjljd6i = messageId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = description;
            this.jAM6dcNA = z13;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.osx7Pl0E;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GU39Hcg)) {
                return false;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && this.aXYSYCVY == gU39Hcg.aXYSYCVY && this.eLbhX59K == gU39Hcg.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp) && this.ivfTYNl == gU39Hcg.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, gU39Hcg.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, gU39Hcg.dUI84) && this.oZ7qYn == gU39Hcg.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, gU39Hcg.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, gU39Hcg.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, gU39Hcg.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, gU39Hcg.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, gU39Hcg.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, gU39Hcg.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, gU39Hcg.yxejkub) && this.mTWLV == gU39Hcg.mTWLV && Intrinsics.areEqual(this.rJCQt16, gU39Hcg.rJCQt16) && this.jAM6dcNA == gU39Hcg.jAM6dcNA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            return ((((((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31) + Boolean.hashCode(this.jAM6dcNA);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public C2.RFQ3AA8 q1ORKN() {
            return this.eszJ2B0a;
        }

        public final androidx.compose.ui.text.LNd998w qLLw0g() {
            return this.rJCQt16;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            C2.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            boolean z10 = this.aXYSYCVY;
            long j10 = this.eLbhX59K;
            String str = this.zDWsfFRp;
            long j11 = this.ivfTYNl;
            String str2 = this.osx7Pl0E;
            String str3 = this.dUI84;
            boolean z11 = this.oZ7qYn;
            String str4 = this.rjljd6i;
            String str5 = this.zPJpxWz;
            String str6 = this.qLLw0g;
            Long l10 = this.q1ORKN;
            String str7 = this.uTIfLNK0;
            String str8 = this.uYRSwDm;
            String str9 = this.yxejkub;
            boolean z12 = this.mTWLV;
            androidx.compose.ui.text.LNd998w lNd998w = this.rJCQt16;
            return "MinAppVersionMessage(message=" + rfq3aa8 + ", isSender=" + z10 + ", timestamp=" + j10 + ", senderId=" + str + ", updatedAt=" + j11 + ", customType=" + str2 + ", uniqueId=" + str3 + ", isSelected=" + z11 + ", messageId=" + str4 + ", bck=" + str5 + ", bcv=" + str6 + ", ptt=" + l10 + ", rawStatus=" + str7 + ", date=" + str8 + ", campaignId=" + str9 + ", readEngageEvent=" + z12 + ", description=" + ((Object) lNd998w) + ", isReplyAllowed=" + this.jAM6dcNA + ")";
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.rjljd6i;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk implements VVpVRy {
        public final String aXYSYCVY;
        public final String bsO5Vo;
        public final String c1pvtY;
        public final long dUI84;
        public final boolean eImdmIyv;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String jAM6dcNA;
        public final boolean mK94T;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final long oZ7qYn;
        public final String osx7Pl0E;
        public final Long oyaOvpOs;
        public final MessagePaymentStatus q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final C2.RFQ3AA8 rjljd6i;
        public final String rtsRj;
        public final String sMxPLer;
        public final boolean uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final RkdvoZ zDWsfFRp;
        public final boolean zPJpxWz;

        public VI3TfJlk(String messageId, String description, String time, RkdvoZ rkdvoZ, String str, String senderPreviewText, long j10, long j11, C2.RFQ3AA8 message, boolean z10, String senderId, MessagePaymentStatus messagePaymentStatus, boolean z11, String title, String customType, boolean z12, String uniqueId, String str2, String str3, Long l10, String str4, String date, String channelUrl, String str5, boolean z13, boolean z14) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = description;
            this.eLbhX59K = time;
            this.zDWsfFRp = rkdvoZ;
            this.ivfTYNl = str;
            this.osx7Pl0E = senderPreviewText;
            this.dUI84 = j10;
            this.oZ7qYn = j11;
            this.rjljd6i = message;
            this.zPJpxWz = z10;
            this.qLLw0g = senderId;
            this.q1ORKN = messagePaymentStatus;
            this.uTIfLNK0 = z11;
            this.uYRSwDm = title;
            this.yxejkub = customType;
            this.mTWLV = z12;
            this.rJCQt16 = uniqueId;
            this.jAM6dcNA = str2;
            this.rtsRj = str3;
            this.oyaOvpOs = l10;
            this.n84TFkA9 = str4;
            this.bsO5Vo = date;
            this.sMxPLer = channelUrl;
            this.c1pvtY = str5;
            this.eImdmIyv = z13;
            this.mK94T = z14;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rJCQt16;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.yxejkub;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy, com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.zPJpxWz;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VI3TfJlk)) {
                return false;
            }
            VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, vI3TfJlk.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, vI3TfJlk.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, vI3TfJlk.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, vI3TfJlk.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, vI3TfJlk.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, vI3TfJlk.osx7Pl0E) && this.dUI84 == vI3TfJlk.dUI84 && this.oZ7qYn == vI3TfJlk.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, vI3TfJlk.rjljd6i) && this.zPJpxWz == vI3TfJlk.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, vI3TfJlk.qLLw0g) && this.q1ORKN == vI3TfJlk.q1ORKN && this.uTIfLNK0 == vI3TfJlk.uTIfLNK0 && Intrinsics.areEqual(this.uYRSwDm, vI3TfJlk.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, vI3TfJlk.yxejkub) && this.mTWLV == vI3TfJlk.mTWLV && Intrinsics.areEqual(this.rJCQt16, vI3TfJlk.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, vI3TfJlk.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, vI3TfJlk.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, vI3TfJlk.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, vI3TfJlk.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, vI3TfJlk.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, vI3TfJlk.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, vI3TfJlk.c1pvtY) && this.eImdmIyv == vI3TfJlk.eImdmIyv && this.mK94T == vI3TfJlk.mK94T;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.dUI84;
        }

        public int hashCode() {
            int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
            RkdvoZ rkdvoZ = this.zDWsfFRp;
            int iHashCode2 = (iHashCode + (rkdvoZ == null ? 0 : rkdvoZ.hashCode())) * 31;
            String str = this.ivfTYNl;
            int iHashCode3 = (((((((((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.osx7Pl0E.hashCode()) * 31) + Long.hashCode(this.dUI84)) * 31) + Long.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + this.qLLw0g.hashCode()) * 31;
            MessagePaymentStatus messagePaymentStatus = this.q1ORKN;
            int iHashCode4 = (((((((((((iHashCode3 + (messagePaymentStatus == null ? 0 : messagePaymentStatus.hashCode())) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 31) + this.uYRSwDm.hashCode()) * 31) + this.yxejkub.hashCode()) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31;
            String str2 = this.jAM6dcNA;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.rtsRj;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l10 = this.oyaOvpOs;
            int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str4 = this.n84TFkA9;
            int iHashCode8 = (((((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.bsO5Vo.hashCode()) * 31) + this.sMxPLer.hashCode()) * 31;
            String str5 = this.c1pvtY;
            return ((((iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.eImdmIyv)) * 31) + Boolean.hashCode(this.mK94T);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.qLLw0g;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.bsO5Vo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.c1pvtY;
        }

        public String q1ORKN() {
            return this.uYRSwDm;
        }

        public String qLLw0g() {
            return this.eLbhX59K;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.eImdmIyv;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy
        public RkdvoZ zDWsfFRp() {
            return this.zDWsfFRp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "SplitMessageMeNotIncluded(messageId=" + this.eszJ2B0a + ", description=" + this.aXYSYCVY + ", time=" + this.eLbhX59K + ", bean=" + this.zDWsfFRp + ", receiverPreviewText=" + this.ivfTYNl + ", senderPreviewText=" + this.osx7Pl0E + ", timestamp=" + this.dUI84 + ", updatedAt=" + this.oZ7qYn + ", message=" + this.rjljd6i + ", isSender=" + this.zPJpxWz + ", senderId=" + this.qLLw0g + ", paymentStatus=" + this.q1ORKN + ", showPayCta=" + this.uTIfLNK0 + ", title=" + this.uYRSwDm + ", customType=" + this.yxejkub + ", isSelected=" + this.mTWLV + ", uniqueId=" + this.rJCQt16 + meAnPBps.SRdlkiTmo + this.jAM6dcNA + ", bcv=" + this.rtsRj + ", ptt=" + this.oyaOvpOs + ", rawStatus=" + this.n84TFkA9 + ", date=" + this.bsO5Vo + ", channelUrl=" + this.sMxPLer + ", campaignId=" + this.c1pvtY + ", readEngageEvent=" + this.eImdmIyv + ", isReplyAllowed=" + this.mK94T + ")";
        }

        public /* synthetic */ VI3TfJlk(String str, String str2, String str3, RkdvoZ rkdvoZ, String str4, String str5, long j10, long j11, C2.RFQ3AA8 rfq3aa8, boolean z10, String str6, MessagePaymentStatus messagePaymentStatus, boolean z11, String str7, String str8, boolean z12, String str9, String str10, String str11, Long l10, String str12, String str13, String str14, String str15, boolean z13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? "" : str2, str3, (i10 & 8) != 0 ? null : rkdvoZ, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? "" : str5, j10, j11, (i10 & 256) != 0 ? new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())) : rfq3aa8, z10, str6, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? MessagePaymentStatus.IDLE : messagePaymentStatus, z11, str7, str8, (32768 & i10) != 0 ? false : z12, str9, str10, str11, l10, str12, str13, str14, (8388608 & i10) != 0 ? null : str15, (16777216 & i10) != 0 ? false : z13, (i10 & 33554432) != 0 ? true : z14);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface VVpVRy extends W7Cnq5 {
        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        boolean eLbhX59K();

        RkdvoZ zDWsfFRp();
    }

    String aXYSYCVY();

    String dUI84();

    boolean eLbhX59K();

    long eszJ2B0a();

    String ivfTYNl();

    String oZ7qYn();

    String osx7Pl0E();

    boolean rjljd6i();

    String zPJpxWz();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final String dUI84;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final boolean mTWLV;
        public final boolean oZ7qYn;
        public final long osx7Pl0E;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final boolean rJCQt16;
        public final String rjljd6i;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public JmXmcSi(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, boolean z13) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = j11;
            this.dUI84 = customType;
            this.oZ7qYn = z11;
            this.rjljd6i = uniqueId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = z13;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rjljd6i;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JmXmcSi)) {
                return false;
            }
            JmXmcSi jmXmcSi = (JmXmcSi) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, jmXmcSi.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jmXmcSi.aXYSYCVY) && this.eLbhX59K == jmXmcSi.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, jmXmcSi.zDWsfFRp) && this.ivfTYNl == jmXmcSi.ivfTYNl && this.osx7Pl0E == jmXmcSi.osx7Pl0E && Intrinsics.areEqual(this.dUI84, jmXmcSi.dUI84) && this.oZ7qYn == jmXmcSi.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, jmXmcSi.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, jmXmcSi.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, jmXmcSi.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, jmXmcSi.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, jmXmcSi.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, jmXmcSi.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, jmXmcSi.yxejkub) && this.mTWLV == jmXmcSi.mTWLV && this.rJCQt16 == jmXmcSi.rJCQt16;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + Long.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            return ((((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + Boolean.hashCode(this.rJCQt16);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            return "UnknownMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", updatedAt=" + this.osx7Pl0E + ", customType=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", uniqueId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", isReplyAllowed=" + this.rJCQt16 + ")";
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ JmXmcSi(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, long j11, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())) : rfq3aa8, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? "" : str2, j10, j11, str3, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, (i10 & 65536) != 0 ? true : z13);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.data.models.messages.W7Cnq5$W7Cnq5, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0947W7Cnq5 implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final String dUI84;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final Y2.U080F jAM6dcNA;
        public final boolean mTWLV;
        public final boolean oZ7qYn;
        public final long osx7Pl0E;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final boolean rJCQt16;
        public final String rjljd6i;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public C0947W7Cnq5(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, boolean z13, Y2.U080F messageHistoryCardData) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(messageHistoryCardData, "messageHistoryCardData");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = j11;
            this.dUI84 = customType;
            this.oZ7qYn = z11;
            this.rjljd6i = uniqueId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = z13;
            this.jAM6dcNA = messageHistoryCardData;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rjljd6i;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0947W7Cnq5)) {
                return false;
            }
            C0947W7Cnq5 c0947W7Cnq5 = (C0947W7Cnq5) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c0947W7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0947W7Cnq5.aXYSYCVY) && this.eLbhX59K == c0947W7Cnq5.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, c0947W7Cnq5.zDWsfFRp) && this.ivfTYNl == c0947W7Cnq5.ivfTYNl && this.osx7Pl0E == c0947W7Cnq5.osx7Pl0E && Intrinsics.areEqual(this.dUI84, c0947W7Cnq5.dUI84) && this.oZ7qYn == c0947W7Cnq5.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, c0947W7Cnq5.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, c0947W7Cnq5.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, c0947W7Cnq5.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, c0947W7Cnq5.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, c0947W7Cnq5.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, c0947W7Cnq5.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, c0947W7Cnq5.yxejkub) && this.mTWLV == c0947W7Cnq5.mTWLV && this.rJCQt16 == c0947W7Cnq5.rJCQt16 && Intrinsics.areEqual(this.jAM6dcNA, c0947W7Cnq5.jAM6dcNA);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + Long.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            return ((((((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + Boolean.hashCode(this.rJCQt16)) * 31) + this.jAM6dcNA.hashCode();
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final Y2.U080F qLLw0g() {
            return this.jAM6dcNA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            return "MaxHistoryMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", updatedAt=" + this.osx7Pl0E + ", customType=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", uniqueId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", isReplyAllowed=" + this.rJCQt16 + ", messageHistoryCardData=" + this.jAM6dcNA + ")";
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ C0947W7Cnq5(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, long j11, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, boolean z13, Y2.U080F u080f, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, rfq3aa8, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? "" : str2, j10, j11, str3, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, (i10 & 65536) != 0 ? false : z13, u080f);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements W7Cnq5 {
        public final boolean aXYSYCVY;
        public final String dUI84;
        public final long eLbhX59K;
        public final C2.RFQ3AA8 eszJ2B0a;
        public final long ivfTYNl;
        public final String jAM6dcNA;
        public final boolean mTWLV;
        public final boolean oZ7qYn;
        public final String osx7Pl0E;
        public final boolean oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final String rjljd6i;
        public final List rtsRj;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public JQAVH(C2.RFQ3AA8 message, boolean z10, long j10, String senderId, long j11, String customType, String uniqueId, boolean z11, String messageId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, String str5, String str6, List list, boolean z13) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(date, "date");
            this.eszJ2B0a = message;
            this.aXYSYCVY = z10;
            this.eLbhX59K = j10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j11;
            this.osx7Pl0E = customType;
            this.dUI84 = uniqueId;
            this.oZ7qYn = z11;
            this.rjljd6i = messageId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = str5;
            this.jAM6dcNA = str6;
            this.rtsRj = list;
            this.oyaOvpOs = z13;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.osx7Pl0E;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JQAVH)) {
                return false;
            }
            JQAVH jqavh = (JQAVH) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && this.aXYSYCVY == jqavh.aXYSYCVY && this.eLbhX59K == jqavh.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, jqavh.zDWsfFRp) && this.ivfTYNl == jqavh.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, jqavh.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, jqavh.dUI84) && this.oZ7qYn == jqavh.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, jqavh.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, jqavh.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, jqavh.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, jqavh.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, jqavh.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, jqavh.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, jqavh.yxejkub) && this.mTWLV == jqavh.mTWLV && Intrinsics.areEqual(this.rJCQt16, jqavh.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, jqavh.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, jqavh.rtsRj) && this.oyaOvpOs == jqavh.oyaOvpOs;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31;
            String str5 = this.rJCQt16;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.jAM6dcNA;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            List list = this.rtsRj;
            return ((iHashCode8 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.oyaOvpOs);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public C2.RFQ3AA8 q1ORKN() {
            return this.eszJ2B0a;
        }

        public final List qLLw0g() {
            return this.rtsRj;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            return "NonSilentAdminMessage(message=" + this.eszJ2B0a + ", isSender=" + this.aXYSYCVY + ", timestamp=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", updatedAt=" + this.ivfTYNl + ", customType=" + this.osx7Pl0E + ", uniqueId=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", messageId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", previewText=" + this.rJCQt16 + ", title=" + this.jAM6dcNA + ", ctasList=" + this.rtsRj + ", isReplyAllowed=" + this.oyaOvpOs + ")";
        }

        public final String uTIfLNK0() {
            return this.jAM6dcNA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.rjljd6i;
        }

        public /* synthetic */ JQAVH(C2.RFQ3AA8 rfq3aa8, boolean z10, long j10, String str, long j11, String str2, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, String str10, String str11, List list, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(rfq3aa8, (i10 & 2) != 0 ? false : z10, j10, (i10 & 8) != 0 ? "" : str, j11, str2, str3, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, str10, str11, list, (i10 & 524288) != 0 ? true : z13);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final String dUI84;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final String jAM6dcNA;
        public final boolean mTWLV;
        public final boolean n84TFkA9;
        public final boolean oZ7qYn;
        public final long osx7Pl0E;
        public final C2.AAnYcst oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final String rjljd6i;
        public final String rtsRj;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public MY3jR(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, String str5, String str6, String str7, C2.AAnYcst aAnYcst, boolean z13) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = j11;
            this.dUI84 = customType;
            this.oZ7qYn = z11;
            this.rjljd6i = uniqueId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = str5;
            this.jAM6dcNA = str6;
            this.rtsRj = str7;
            this.oyaOvpOs = aAnYcst;
            this.n84TFkA9 = z13;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rjljd6i;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && this.ivfTYNl == mY3jR.ivfTYNl && this.osx7Pl0E == mY3jR.osx7Pl0E && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && this.oZ7qYn == mY3jR.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, mY3jR.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, mY3jR.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, mY3jR.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, mY3jR.yxejkub) && this.mTWLV == mY3jR.mTWLV && Intrinsics.areEqual(this.rJCQt16, mY3jR.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, mY3jR.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, mY3jR.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, mY3jR.oyaOvpOs) && this.n84TFkA9 == mY3jR.n84TFkA9;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + Long.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31;
            String str5 = this.rJCQt16;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.jAM6dcNA;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.rtsRj;
            int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
            C2.AAnYcst aAnYcst = this.oyaOvpOs;
            return ((iHashCode9 + (aAnYcst != null ? aAnYcst.hashCode() : 0)) * 31) + Boolean.hashCode(this.n84TFkA9);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final String q1ORKN() {
            return this.rJCQt16;
        }

        public final C2.AAnYcst qLLw0g() {
            return this.oyaOvpOs;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            return "AdminMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", updatedAt=" + this.osx7Pl0E + ", customType=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", uniqueId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", leftIcon=" + this.rJCQt16 + ", rightIcon=" + this.jAM6dcNA + ", previewText=" + this.rtsRj + ", ctaDetails=" + this.oyaOvpOs + ", isReplyAllowed=" + this.n84TFkA9 + ")";
        }

        public C2.RFQ3AA8 uTIfLNK0() {
            return this.aXYSYCVY;
        }

        public final String uYRSwDm() {
            return this.jAM6dcNA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ MY3jR(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, long j11, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, String str10, String str11, String str12, C2.AAnYcst aAnYcst, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, rfq3aa8, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? "" : str2, j10, j11, str3, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, str10, str11, str12, (524288 & i10) != 0 ? null : aAnYcst, (i10 & 1048576) != 0 ? true : z13);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final boolean bsO5Vo;
        public final String dUI84;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final MCUSO jAM6dcNA;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final boolean oZ7qYn;
        public final long osx7Pl0E;
        public final String oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final ChatMessageState rJCQt16;
        public final String rjljd6i;
        public final String rtsRj;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public HicDZW(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, ChatMessageState messageState, MCUSO messageParams, String time, String str5, String str6, boolean z13) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(messageParams, "messageParams");
            Intrinsics.checkNotNullParameter(time, "time");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = j11;
            this.dUI84 = customType;
            this.oZ7qYn = z11;
            this.rjljd6i = uniqueId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = messageState;
            this.jAM6dcNA = messageParams;
            this.rtsRj = time;
            this.oyaOvpOs = str5;
            this.n84TFkA9 = str6;
            this.bsO5Vo = z13;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rjljd6i;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HicDZW)) {
                return false;
            }
            HicDZW hicDZW = (HicDZW) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, hicDZW.aXYSYCVY) && this.eLbhX59K == hicDZW.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, hicDZW.zDWsfFRp) && this.ivfTYNl == hicDZW.ivfTYNl && this.osx7Pl0E == hicDZW.osx7Pl0E && Intrinsics.areEqual(this.dUI84, hicDZW.dUI84) && this.oZ7qYn == hicDZW.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, hicDZW.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, hicDZW.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, hicDZW.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, hicDZW.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, hicDZW.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, hicDZW.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, hicDZW.yxejkub) && this.mTWLV == hicDZW.mTWLV && this.rJCQt16 == hicDZW.rJCQt16 && Intrinsics.areEqual(this.jAM6dcNA, hicDZW.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, hicDZW.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, hicDZW.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, hicDZW.n84TFkA9) && this.bsO5Vo == hicDZW.bsO5Vo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + Long.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31) + this.jAM6dcNA.hashCode()) * 31) + this.rtsRj.hashCode()) * 31;
            String str5 = this.oyaOvpOs;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.n84TFkA9;
            return ((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.bsO5Vo);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final ChatMessageState q1ORKN() {
            return this.rJCQt16;
        }

        public final MCUSO qLLw0g() {
            return this.jAM6dcNA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            return "NewGenericMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", updatedAt=" + this.osx7Pl0E + ", customType=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", uniqueId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", messageState=" + this.rJCQt16 + ", messageParams=" + this.jAM6dcNA + ", time=" + this.rtsRj + ", previewText=" + this.oyaOvpOs + ", replyContent=" + this.n84TFkA9 + ", isReplyAllowed=" + this.bsO5Vo + ")";
        }

        public final String uTIfLNK0() {
            return this.rtsRj;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ HicDZW(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, long j11, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, ChatMessageState chatMessageState, MCUSO mcuso, String str10, String str11, String str12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())) : rfq3aa8, z10, str2, j10, j11, str3, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, chatMessageState, mcuso, str10, (524288 & i10) != 0 ? null : str11, (1048576 & i10) != 0 ? null : str12, (i10 & 2097152) != 0 ? true : z13);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final boolean bsO5Vo;
        public final String dUI84;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final String jAM6dcNA;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final boolean oZ7qYn;
        public final long osx7Pl0E;
        public final C2.HicDZW oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final ChatMessageState rJCQt16;
        public final String rjljd6i;
        public final C2.GU39Hcg rtsRj;
        public final boolean sMxPLer;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public NUIvmoc(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, ChatMessageState messageState, String time, C2.GU39Hcg gU39Hcg, C2.HicDZW hicDZW, String str5, boolean z13, boolean z14) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(time, "time");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = j11;
            this.dUI84 = customType;
            this.oZ7qYn = z11;
            this.rjljd6i = uniqueId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = messageState;
            this.jAM6dcNA = time;
            this.rtsRj = gU39Hcg;
            this.oyaOvpOs = hicDZW;
            this.n84TFkA9 = str5;
            this.bsO5Vo = z13;
            this.sMxPLer = z14;
        }

        public static /* synthetic */ NUIvmoc q1ORKN(NUIvmoc nUIvmoc, String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, long j11, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, ChatMessageState chatMessageState, String str10, C2.GU39Hcg gU39Hcg, C2.HicDZW hicDZW, String str11, boolean z13, boolean z14, int i10, Object obj) {
            boolean z15;
            boolean z16;
            String str12 = (i10 & 1) != 0 ? nUIvmoc.eszJ2B0a : str;
            C2.RFQ3AA8 rfq3aa9 = (i10 & 2) != 0 ? nUIvmoc.aXYSYCVY : rfq3aa8;
            boolean z17 = (i10 & 4) != 0 ? nUIvmoc.eLbhX59K : z10;
            String str13 = (i10 & 8) != 0 ? nUIvmoc.zDWsfFRp : str2;
            long j12 = (i10 & 16) != 0 ? nUIvmoc.ivfTYNl : j10;
            long j13 = (i10 & 32) != 0 ? nUIvmoc.osx7Pl0E : j11;
            String str14 = (i10 & 64) != 0 ? nUIvmoc.dUI84 : str3;
            boolean z18 = (i10 & 128) != 0 ? nUIvmoc.oZ7qYn : z11;
            String str15 = (i10 & 256) != 0 ? nUIvmoc.rjljd6i : str4;
            String str16 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? nUIvmoc.zPJpxWz : str5;
            String str17 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? nUIvmoc.qLLw0g : str6;
            Long l11 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? nUIvmoc.q1ORKN : l10;
            String str18 = str12;
            String str19 = (i10 & 4096) != 0 ? nUIvmoc.uTIfLNK0 : str7;
            String str20 = (i10 & 8192) != 0 ? nUIvmoc.uYRSwDm : str8;
            String str21 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? nUIvmoc.yxejkub : str9;
            boolean z19 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? nUIvmoc.mTWLV : z12;
            ChatMessageState chatMessageState2 = (i10 & 65536) != 0 ? nUIvmoc.rJCQt16 : chatMessageState;
            String str22 = (i10 & 131072) != 0 ? nUIvmoc.jAM6dcNA : str10;
            C2.GU39Hcg gU39Hcg2 = (i10 & 262144) != 0 ? nUIvmoc.rtsRj : gU39Hcg;
            C2.HicDZW hicDZW2 = (i10 & 524288) != 0 ? nUIvmoc.oyaOvpOs : hicDZW;
            String str23 = (i10 & 1048576) != 0 ? nUIvmoc.n84TFkA9 : str11;
            boolean z20 = (i10 & 2097152) != 0 ? nUIvmoc.bsO5Vo : z13;
            if ((i10 & 4194304) != 0) {
                z16 = z20;
                z15 = nUIvmoc.sMxPLer;
            } else {
                z15 = z14;
                z16 = z20;
            }
            return nUIvmoc.qLLw0g(str18, rfq3aa9, z17, str13, j12, j13, str14, z18, str15, str16, str17, l11, str19, str20, str21, z19, chatMessageState2, str22, gU39Hcg2, hicDZW2, str23, z16, z15);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rjljd6i;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NUIvmoc)) {
                return false;
            }
            NUIvmoc nUIvmoc = (NUIvmoc) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, nUIvmoc.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY) && this.eLbhX59K == nUIvmoc.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, nUIvmoc.zDWsfFRp) && this.ivfTYNl == nUIvmoc.ivfTYNl && this.osx7Pl0E == nUIvmoc.osx7Pl0E && Intrinsics.areEqual(this.dUI84, nUIvmoc.dUI84) && this.oZ7qYn == nUIvmoc.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, nUIvmoc.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, nUIvmoc.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, nUIvmoc.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, nUIvmoc.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, nUIvmoc.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, nUIvmoc.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, nUIvmoc.yxejkub) && this.mTWLV == nUIvmoc.mTWLV && this.rJCQt16 == nUIvmoc.rJCQt16 && Intrinsics.areEqual(this.jAM6dcNA, nUIvmoc.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, nUIvmoc.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, nUIvmoc.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, nUIvmoc.n84TFkA9) && this.bsO5Vo == nUIvmoc.bsO5Vo && this.sMxPLer == nUIvmoc.sMxPLer;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + Long.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31) + this.jAM6dcNA.hashCode()) * 31;
            C2.GU39Hcg gU39Hcg = this.rtsRj;
            int iHashCode7 = (iHashCode6 + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31;
            C2.HicDZW hicDZW = this.oyaOvpOs;
            int iHashCode8 = (iHashCode7 + (hicDZW == null ? 0 : hicDZW.hashCode())) * 31;
            String str5 = this.n84TFkA9;
            return ((((iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.bsO5Vo)) * 31) + Boolean.hashCode(this.sMxPLer);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final boolean jAM6dcNA() {
            return this.bsO5Vo;
        }

        public final C2.HicDZW mTWLV() {
            return this.oyaOvpOs;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final NUIvmoc qLLw0g(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, ChatMessageState messageState, String time, C2.GU39Hcg gU39Hcg, C2.HicDZW hicDZW, String str5, boolean z13, boolean z14) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(time, "time");
            return new NUIvmoc(messageId, message, z10, senderId, j10, j11, customType, z11, uniqueId, str, str2, l10, str3, date, str4, z12, messageState, time, gU39Hcg, hicDZW, str5, z13, z14);
        }

        public final String rJCQt16() {
            return this.jAM6dcNA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public boolean rtsRj() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "TextMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", updatedAt=" + this.osx7Pl0E + ", customType=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", uniqueId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", messageState=" + this.rJCQt16 + ", time=" + this.jAM6dcNA + ", replyModel=" + this.rtsRj + ", senderData=" + this.oyaOvpOs + ", mentionedTemplate=" + this.n84TFkA9 + ", isForwardedMessage=" + this.bsO5Vo + ", isReplyAllowed=" + this.sMxPLer + ")";
        }

        public C2.RFQ3AA8 uTIfLNK0() {
            return this.aXYSYCVY;
        }

        public final ChatMessageState uYRSwDm() {
            return this.rJCQt16;
        }

        public final C2.GU39Hcg yxejkub() {
            return this.rtsRj;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ NUIvmoc(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, long j11, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, ChatMessageState chatMessageState, String str10, C2.GU39Hcg gU39Hcg, C2.HicDZW hicDZW, String str11, boolean z13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, rfq3aa8, z10, str2, j10, j11, str3, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, chatMessageState, str10, (262144 & i10) != 0 ? null : gU39Hcg, (524288 & i10) != 0 ? null : hicDZW, (1048576 & i10) != 0 ? null : str11, z13, (i10 & 4194304) != 0 ? true : z14);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final long bsO5Vo;
        public final boolean c1pvtY;
        public final boolean dUI84;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final ComposeList jAM6dcNA;
        public final String mTWLV;
        public final C2.HicDZW n84TFkA9;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final String oyaOvpOs;
        public final String q1ORKN;
        public final Long qLLw0g;
        public final ChatMessageState rJCQt16;
        public final String rjljd6i;
        public final boolean rtsRj;
        public final String sMxPLer;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final boolean yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public RFQ3AA8(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, String customType, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, String time, ChatMessageState messageState, ComposeList contacts, boolean z13, String str5, C2.HicDZW hicDZW, long j11, String str6, boolean z14) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = customType;
            this.dUI84 = z11;
            this.oZ7qYn = uniqueId;
            this.rjljd6i = str;
            this.zPJpxWz = str2;
            this.qLLw0g = l10;
            this.q1ORKN = str3;
            this.uTIfLNK0 = date;
            this.uYRSwDm = str4;
            this.yxejkub = z12;
            this.mTWLV = time;
            this.rJCQt16 = messageState;
            this.jAM6dcNA = contacts;
            this.rtsRj = z13;
            this.oyaOvpOs = str5;
            this.n84TFkA9 = hicDZW;
            this.bsO5Vo = j11;
            this.sMxPLer = str6;
            this.c1pvtY = z14;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.oZ7qYn;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.osx7Pl0E;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.eLbhX59K == rfq3aa8.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && this.ivfTYNl == rfq3aa8.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, rfq3aa8.osx7Pl0E) && this.dUI84 == rfq3aa8.dUI84 && Intrinsics.areEqual(this.oZ7qYn, rfq3aa8.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, rfq3aa8.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, rfq3aa8.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, rfq3aa8.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, rfq3aa8.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, rfq3aa8.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, rfq3aa8.uYRSwDm) && this.yxejkub == rfq3aa8.yxejkub && Intrinsics.areEqual(this.mTWLV, rfq3aa8.mTWLV) && this.rJCQt16 == rfq3aa8.rJCQt16 && Intrinsics.areEqual(this.jAM6dcNA, rfq3aa8.jAM6dcNA) && this.rtsRj == rfq3aa8.rtsRj && Intrinsics.areEqual(this.oyaOvpOs, rfq3aa8.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, rfq3aa8.n84TFkA9) && this.bsO5Vo == rfq3aa8.bsO5Vo && Intrinsics.areEqual(this.sMxPLer, rfq3aa8.sMxPLer) && this.c1pvtY == rfq3aa8.c1pvtY;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + Boolean.hashCode(this.dUI84)) * 31) + this.oZ7qYn.hashCode()) * 31;
            String str = this.rjljd6i;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.zPJpxWz;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.qLLw0g;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.q1ORKN;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uTIfLNK0.hashCode()) * 31;
            String str4 = this.uYRSwDm;
            int iHashCode6 = (((((((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.yxejkub)) * 31) + this.mTWLV.hashCode()) * 31) + this.rJCQt16.hashCode()) * 31) + this.jAM6dcNA.hashCode()) * 31) + Boolean.hashCode(this.rtsRj)) * 31;
            String str5 = this.oyaOvpOs;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            C2.HicDZW hicDZW = this.n84TFkA9;
            int iHashCode8 = (((iHashCode7 + (hicDZW == null ? 0 : hicDZW.hashCode())) * 31) + Long.hashCode(this.bsO5Vo)) * 31;
            String str6 = this.sMxPLer;
            return ((iHashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.c1pvtY);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final boolean mTWLV() {
            return this.rtsRj;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uTIfLNK0;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.uYRSwDm;
        }

        public final String q1ORKN() {
            return this.sMxPLer;
        }

        public final ComposeList qLLw0g() {
            return this.jAM6dcNA;
        }

        public boolean rJCQt16() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.yxejkub;
        }

        public String toString() {
            return "ContactMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", customType=" + this.osx7Pl0E + ", isSelected=" + this.dUI84 + ", uniqueId=" + this.oZ7qYn + ", bck=" + this.rjljd6i + ", bcv=" + this.zPJpxWz + ", ptt=" + this.qLLw0g + ", rawStatus=" + this.q1ORKN + ", date=" + this.uTIfLNK0 + ", campaignId=" + this.uYRSwDm + ", readEngageEvent=" + this.yxejkub + ", time=" + this.mTWLV + ", messageState=" + this.rJCQt16 + ", contacts=" + this.jAM6dcNA + ", isForwardedMessage=" + this.rtsRj + ", rawData=" + this.oyaOvpOs + ", senderData=" + this.n84TFkA9 + ", updatedAt=" + this.bsO5Vo + ", data=" + this.sMxPLer + ", isReplyAllowed=" + this.c1pvtY + ")";
        }

        public final ChatMessageState uTIfLNK0() {
            return this.rJCQt16;
        }

        public final C2.HicDZW uYRSwDm() {
            return this.n84TFkA9;
        }

        public final String yxejkub() {
            return this.mTWLV;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ RFQ3AA8(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, String str10, ChatMessageState chatMessageState, ComposeList composeList, boolean z13, String str11, C2.HicDZW hicDZW, long j11, String str12, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())) : rfq3aa8, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? "" : str2, j10, str3, (i10 & 64) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & 8192) != 0 ? null : str9, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z12, str10, chatMessageState, composeList, (262144 & i10) != 0 ? false : z13, str11, (1048576 & i10) != 0 ? null : hicDZW, j11, (4194304 & i10) != 0 ? null : str12, (i10 & 8388608) != 0 ? true : z14);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final C2.HicDZW bsO5Vo;
        public final String c1pvtY;
        public final long dUI84;
        public final boolean eImdmIyv;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final String jAM6dcNA;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final boolean oZ7qYn;
        public final String osx7Pl0E;
        public final boolean oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final String rjljd6i;
        public final ChatMessageState rtsRj;
        public final String sMxPLer;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public AAnYcst(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, String customType, long j11, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, String time, String str5, ChatMessageState messageState, boolean z13, String str6, C2.HicDZW hicDZW, String str7, String str8, boolean z14) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = customType;
            this.dUI84 = j11;
            this.oZ7qYn = z11;
            this.rjljd6i = uniqueId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = time;
            this.jAM6dcNA = str5;
            this.rtsRj = messageState;
            this.oyaOvpOs = z13;
            this.n84TFkA9 = str6;
            this.bsO5Vo = hicDZW;
            this.sMxPLer = str7;
            this.c1pvtY = str8;
            this.eImdmIyv = z14;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rjljd6i;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.osx7Pl0E;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && this.ivfTYNl == aAnYcst.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && this.dUI84 == aAnYcst.dUI84 && this.oZ7qYn == aAnYcst.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, aAnYcst.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, aAnYcst.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, aAnYcst.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, aAnYcst.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, aAnYcst.yxejkub) && this.mTWLV == aAnYcst.mTWLV && Intrinsics.areEqual(this.rJCQt16, aAnYcst.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, aAnYcst.jAM6dcNA) && this.rtsRj == aAnYcst.rtsRj && this.oyaOvpOs == aAnYcst.oyaOvpOs && Intrinsics.areEqual(this.n84TFkA9, aAnYcst.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, aAnYcst.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, aAnYcst.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, aAnYcst.c1pvtY) && this.eImdmIyv == aAnYcst.eImdmIyv;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + Long.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31;
            String str5 = this.jAM6dcNA;
            int iHashCode7 = (((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.rtsRj.hashCode()) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31;
            String str6 = this.n84TFkA9;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            C2.HicDZW hicDZW = this.bsO5Vo;
            int iHashCode9 = (iHashCode8 + (hicDZW == null ? 0 : hicDZW.hashCode())) * 31;
            String str7 = this.sMxPLer;
            int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.c1pvtY;
            return ((iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31) + Boolean.hashCode(this.eImdmIyv);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final boolean mTWLV() {
            return this.oyaOvpOs;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final ChatMessageState q1ORKN() {
            return this.rtsRj;
        }

        public final String qLLw0g() {
            return this.sMxPLer;
        }

        public boolean rJCQt16() {
            return this.oZ7qYn;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            return "AudioMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", customType=" + this.osx7Pl0E + ", updatedAt=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", uniqueId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", time=" + this.rJCQt16 + ", localFileUri=" + this.jAM6dcNA + ", messageState=" + this.rtsRj + ", isForwardedMessage=" + this.oyaOvpOs + ", fileName=" + this.n84TFkA9 + ", senderData=" + this.bsO5Vo + ", fileUrl=" + this.sMxPLer + ", requestId=" + this.c1pvtY + ", isReplyAllowed=" + this.eImdmIyv + ")";
        }

        public final String uTIfLNK0() {
            return this.c1pvtY;
        }

        public final C2.HicDZW uYRSwDm() {
            return this.bsO5Vo;
        }

        public final String yxejkub() {
            return this.rJCQt16;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ AAnYcst(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, String str3, long j11, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, String str10, String str11, ChatMessageState chatMessageState, boolean z13, String str12, C2.HicDZW hicDZW, String str13, String str14, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())) : rfq3aa8, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? "" : str2, j10, str3, j11, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, str10, str11, chatMessageState, z13, str12, (2097152 & i10) != 0 ? null : hicDZW, (4194304 & i10) != 0 ? null : str13, (8388608 & i10) != 0 ? null : str14, (i10 & 16777216) != 0 ? true : z14);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r implements W7Cnq5 {
        public final boolean aXYSYCVY;
        public final String bsO5Vo;
        public final boolean c1pvtY;
        public final String dUI84;
        public final IMpOqqn eImdmIyv;
        public final String eLbhX59K;
        public final C2.RFQ3AA8 eszJ2B0a;
        public final long ivfTYNl;
        public final C2.GU39Hcg jAM6dcNA;
        public final boolean mK94T;
        public final boolean mTWLV;
        public final ChatMessageState n84TFkA9;
        public final boolean oZ7qYn;
        public final String osx7Pl0E;
        public final String oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final String rjljd6i;
        public final String rtsRj;
        public final ComposeList sMxPLer;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final long zDWsfFRp;
        public final String zPJpxWz;

        public AXWzg4r(C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, String uniqueId, boolean z11, String messageId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, String displayAmount, C2.GU39Hcg gU39Hcg, String description, String time, ChatMessageState messageState, String title, ComposeList composeList, boolean z13, IMpOqqn iMpOqqn, boolean z14) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(title, "title");
            this.eszJ2B0a = message;
            this.aXYSYCVY = z10;
            this.eLbhX59K = senderId;
            this.zDWsfFRp = j10;
            this.ivfTYNl = j11;
            this.osx7Pl0E = customType;
            this.dUI84 = uniqueId;
            this.oZ7qYn = z11;
            this.rjljd6i = messageId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = displayAmount;
            this.jAM6dcNA = gU39Hcg;
            this.rtsRj = description;
            this.oyaOvpOs = time;
            this.n84TFkA9 = messageState;
            this.bsO5Vo = title;
            this.sMxPLer = composeList;
            this.c1pvtY = z13;
            this.eImdmIyv = iMpOqqn;
            this.mK94T = z14;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.osx7Pl0E;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AXWzg4r)) {
                return false;
            }
            AXWzg4r aXWzg4r = (AXWzg4r) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aXWzg4r.eszJ2B0a) && this.aXYSYCVY == aXWzg4r.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aXWzg4r.eLbhX59K) && this.zDWsfFRp == aXWzg4r.zDWsfFRp && this.ivfTYNl == aXWzg4r.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, aXWzg4r.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aXWzg4r.dUI84) && this.oZ7qYn == aXWzg4r.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, aXWzg4r.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aXWzg4r.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, aXWzg4r.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, aXWzg4r.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, aXWzg4r.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, aXWzg4r.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, aXWzg4r.yxejkub) && this.mTWLV == aXWzg4r.mTWLV && Intrinsics.areEqual(this.rJCQt16, aXWzg4r.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, aXWzg4r.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, aXWzg4r.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, aXWzg4r.oyaOvpOs) && this.n84TFkA9 == aXWzg4r.n84TFkA9 && Intrinsics.areEqual(this.bsO5Vo, aXWzg4r.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, aXWzg4r.sMxPLer) && this.c1pvtY == aXWzg4r.c1pvtY && Intrinsics.areEqual(this.eImdmIyv, aXWzg4r.eImdmIyv) && this.mK94T == aXWzg4r.mK94T;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31;
            C2.GU39Hcg gU39Hcg = this.jAM6dcNA;
            int iHashCode7 = (((((((((iHashCode6 + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31) + this.rtsRj.hashCode()) * 31) + this.oyaOvpOs.hashCode()) * 31) + this.n84TFkA9.hashCode()) * 31) + this.bsO5Vo.hashCode()) * 31;
            ComposeList composeList = this.sMxPLer;
            int iHashCode8 = (((iHashCode7 + (composeList == null ? 0 : composeList.hashCode())) * 31) + Boolean.hashCode(this.c1pvtY)) * 31;
            IMpOqqn iMpOqqn = this.eImdmIyv;
            return ((iHashCode8 + (iMpOqqn != null ? iMpOqqn.hashCode() : 0)) * 31) + Boolean.hashCode(this.mK94T);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.eLbhX59K;
        }

        public final String mTWLV() {
            return this.oyaOvpOs;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final String q1ORKN() {
            return this.rtsRj;
        }

        public final IMpOqqn qLLw0g() {
            return this.eImdmIyv;
        }

        public final String rJCQt16() {
            return this.bsO5Vo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            return "UPIResponseMessage(message=" + this.eszJ2B0a + ", isSender=" + this.aXYSYCVY + ", senderId=" + this.eLbhX59K + ", timestamp=" + this.zDWsfFRp + ", updatedAt=" + this.ivfTYNl + ", customType=" + this.osx7Pl0E + ", uniqueId=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", messageId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", displayAmount=" + this.rJCQt16 + ", replyMessage=" + this.jAM6dcNA + ", description=" + this.rtsRj + ", time=" + this.oyaOvpOs + ", messageState=" + this.n84TFkA9 + ", title=" + this.bsO5Vo + ", ctasList=" + this.sMxPLer + ", showReqIcon=" + this.c1pvtY + ", data=" + this.eImdmIyv + ", isReplyAllowed=" + this.mK94T + ")";
        }

        public final String uTIfLNK0() {
            return this.rJCQt16;
        }

        public final ChatMessageState uYRSwDm() {
            return this.n84TFkA9;
        }

        public final C2.GU39Hcg yxejkub() {
            return this.jAM6dcNA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.rjljd6i;
        }

        public /* synthetic */ AXWzg4r(C2.RFQ3AA8 rfq3aa8, boolean z10, String str, long j10, long j11, String str2, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, String str10, C2.GU39Hcg gU39Hcg, String str11, String str12, ChatMessageState chatMessageState, String str13, ComposeList composeList, boolean z13, IMpOqqn iMpOqqn, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())) : rfq3aa8, z10, str, j10, j11, str2, str3, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, str10, (131072 & i10) != 0 ? null : gU39Hcg, str11, str12, chatMessageState, str13, composeList, z13, iMpOqqn, (i10 & 33554432) != 0 ? true : z14);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final C2.HicDZW bsO5Vo;
        public final A2.MY3jR c1pvtY;
        public final long dUI84;
        public final String eImdmIyv;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final String jAM6dcNA;
        public final boolean mK94T;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final boolean oZ7qYn;
        public final String osx7Pl0E;
        public final boolean oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final String rjljd6i;
        public final ChatMessageState rtsRj;
        public final Long sMxPLer;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public LNd998w(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, String customType, long j11, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, String time, String str5, ChatMessageState messageState, boolean z13, String str6, C2.HicDZW hicDZW, Long l11, A2.MY3jR fileItem, String str7, boolean z14) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(fileItem, "fileItem");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = customType;
            this.dUI84 = j11;
            this.oZ7qYn = z11;
            this.rjljd6i = uniqueId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = time;
            this.jAM6dcNA = str5;
            this.rtsRj = messageState;
            this.oyaOvpOs = z13;
            this.n84TFkA9 = str6;
            this.bsO5Vo = hicDZW;
            this.sMxPLer = l11;
            this.c1pvtY = fileItem;
            this.eImdmIyv = str7;
            this.mK94T = z14;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rjljd6i;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.osx7Pl0E;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && this.eLbhX59K == lNd998w.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && this.ivfTYNl == lNd998w.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E) && this.dUI84 == lNd998w.dUI84 && this.oZ7qYn == lNd998w.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, lNd998w.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, lNd998w.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, lNd998w.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, lNd998w.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, lNd998w.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, lNd998w.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, lNd998w.yxejkub) && this.mTWLV == lNd998w.mTWLV && Intrinsics.areEqual(this.rJCQt16, lNd998w.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, lNd998w.jAM6dcNA) && this.rtsRj == lNd998w.rtsRj && this.oyaOvpOs == lNd998w.oyaOvpOs && Intrinsics.areEqual(this.n84TFkA9, lNd998w.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, lNd998w.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, lNd998w.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, lNd998w.c1pvtY) && Intrinsics.areEqual(this.eImdmIyv, lNd998w.eImdmIyv) && this.mK94T == lNd998w.mK94T;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + Long.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31;
            String str5 = this.jAM6dcNA;
            int iHashCode7 = (((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.rtsRj.hashCode()) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31;
            String str6 = this.n84TFkA9;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            C2.HicDZW hicDZW = this.bsO5Vo;
            int iHashCode9 = (iHashCode8 + (hicDZW == null ? 0 : hicDZW.hashCode())) * 31;
            Long l11 = this.sMxPLer;
            int iHashCode10 = (((iHashCode9 + (l11 == null ? 0 : l11.hashCode())) * 31) + this.c1pvtY.hashCode()) * 31;
            String str7 = this.eImdmIyv;
            return ((iHashCode10 + (str7 != null ? str7.hashCode() : 0)) * 31) + Boolean.hashCode(this.mK94T);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public boolean jAM6dcNA() {
            return this.oZ7qYn;
        }

        public final String mTWLV() {
            return this.rJCQt16;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final A2.MY3jR q1ORKN() {
            return this.c1pvtY;
        }

        public final Long qLLw0g() {
            return this.sMxPLer;
        }

        public final boolean rJCQt16() {
            return this.oyaOvpOs;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            return "FileMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", customType=" + this.osx7Pl0E + ", updatedAt=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", uniqueId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", time=" + this.rJCQt16 + ", localFileUri=" + this.jAM6dcNA + ", messageState=" + this.rtsRj + ", isForwardedMessage=" + this.oyaOvpOs + ", fileName=" + this.n84TFkA9 + ", senderData=" + this.bsO5Vo + ", fileDownloadManagerId=" + this.sMxPLer + ", fileItem=" + this.c1pvtY + ", fileUrl=" + this.eImdmIyv + ", isReplyAllowed=" + this.mK94T + ")";
        }

        public final String uTIfLNK0() {
            return this.jAM6dcNA;
        }

        public final ChatMessageState uYRSwDm() {
            return this.rtsRj;
        }

        public final C2.HicDZW yxejkub() {
            return this.bsO5Vo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ LNd998w(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, String str3, long j11, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, String str10, String str11, ChatMessageState chatMessageState, boolean z13, String str12, C2.HicDZW hicDZW, Long l11, A2.MY3jR mY3jR, String str13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())) : rfq3aa8, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? "" : str2, j10, str3, j11, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, str10, str11, chatMessageState, (524288 & i10) != 0 ? false : z13, str12, (2097152 & i10) != 0 ? null : hicDZW, l11, mY3jR, (16777216 & i10) != 0 ? null : str13, (i10 & 33554432) != 0 ? true : z14);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 implements W7Cnq5 {
        public final boolean aXYSYCVY;
        public final String bsO5Vo;
        public final boolean c1pvtY;
        public final String dUI84;
        public final IMpOqqn eImdmIyv;
        public final String eLbhX59K;
        public final C2.RFQ3AA8 eszJ2B0a;
        public final long ivfTYNl;
        public final C2.GU39Hcg jAM6dcNA;
        public final boolean mK94T;
        public final boolean mTWLV;
        public final ChatMessageState n84TFkA9;
        public final boolean oZ7qYn;
        public final String osx7Pl0E;
        public final String oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final String rjljd6i;
        public final String rtsRj;
        public final ComposeList sMxPLer;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final long zDWsfFRp;
        public final String zPJpxWz;

        public O5Z56VT6(C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, String uniqueId, boolean z11, String messageId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, String displayAmount, C2.GU39Hcg gU39Hcg, String description, String time, ChatMessageState messageState, String title, ComposeList composeList, boolean z13, IMpOqqn iMpOqqn, boolean z14) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(title, "title");
            this.eszJ2B0a = message;
            this.aXYSYCVY = z10;
            this.eLbhX59K = senderId;
            this.zDWsfFRp = j10;
            this.ivfTYNl = j11;
            this.osx7Pl0E = customType;
            this.dUI84 = uniqueId;
            this.oZ7qYn = z11;
            this.rjljd6i = messageId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = displayAmount;
            this.jAM6dcNA = gU39Hcg;
            this.rtsRj = description;
            this.oyaOvpOs = time;
            this.n84TFkA9 = messageState;
            this.bsO5Vo = title;
            this.sMxPLer = composeList;
            this.c1pvtY = z13;
            this.eImdmIyv = iMpOqqn;
            this.mK94T = z14;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.osx7Pl0E;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof O5Z56VT6)) {
                return false;
            }
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, o5z56vt6.eszJ2B0a) && this.aXYSYCVY == o5z56vt6.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, o5z56vt6.eLbhX59K) && this.zDWsfFRp == o5z56vt6.zDWsfFRp && this.ivfTYNl == o5z56vt6.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, o5z56vt6.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, o5z56vt6.dUI84) && this.oZ7qYn == o5z56vt6.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, o5z56vt6.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, o5z56vt6.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, o5z56vt6.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, o5z56vt6.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, o5z56vt6.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, o5z56vt6.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, o5z56vt6.yxejkub) && this.mTWLV == o5z56vt6.mTWLV && Intrinsics.areEqual(this.rJCQt16, o5z56vt6.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, o5z56vt6.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, o5z56vt6.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, o5z56vt6.oyaOvpOs) && this.n84TFkA9 == o5z56vt6.n84TFkA9 && Intrinsics.areEqual(this.bsO5Vo, o5z56vt6.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, o5z56vt6.sMxPLer) && this.c1pvtY == o5z56vt6.c1pvtY && Intrinsics.areEqual(this.eImdmIyv, o5z56vt6.eImdmIyv) && this.mK94T == o5z56vt6.mK94T;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31;
            C2.GU39Hcg gU39Hcg = this.jAM6dcNA;
            int iHashCode7 = (((((((((iHashCode6 + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31) + this.rtsRj.hashCode()) * 31) + this.oyaOvpOs.hashCode()) * 31) + this.n84TFkA9.hashCode()) * 31) + this.bsO5Vo.hashCode()) * 31;
            ComposeList composeList = this.sMxPLer;
            int iHashCode8 = (((iHashCode7 + (composeList == null ? 0 : composeList.hashCode())) * 31) + Boolean.hashCode(this.c1pvtY)) * 31;
            IMpOqqn iMpOqqn = this.eImdmIyv;
            return ((iHashCode8 + (iMpOqqn != null ? iMpOqqn.hashCode() : 0)) * 31) + Boolean.hashCode(this.mK94T);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.eLbhX59K;
        }

        public final String mTWLV() {
            return this.oyaOvpOs;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final String q1ORKN() {
            return this.rtsRj;
        }

        public final IMpOqqn qLLw0g() {
            return this.eImdmIyv;
        }

        public final String rJCQt16() {
            return this.bsO5Vo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public String toString() {
            return "UPIRequestMessage(message=" + this.eszJ2B0a + ", isSender=" + this.aXYSYCVY + ", senderId=" + this.eLbhX59K + ", timestamp=" + this.zDWsfFRp + ", updatedAt=" + this.ivfTYNl + ", customType=" + this.osx7Pl0E + ", uniqueId=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", messageId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", displayAmount=" + this.rJCQt16 + ", replyMessage=" + this.jAM6dcNA + ", description=" + this.rtsRj + ", time=" + this.oyaOvpOs + ", messageState=" + this.n84TFkA9 + ", title=" + this.bsO5Vo + ", ctasList=" + this.sMxPLer + ", showReqIcon=" + this.c1pvtY + ", data=" + this.eImdmIyv + ", isReplyAllowed=" + this.mK94T + ")";
        }

        public final String uTIfLNK0() {
            return this.rJCQt16;
        }

        public final ChatMessageState uYRSwDm() {
            return this.n84TFkA9;
        }

        public final C2.GU39Hcg yxejkub() {
            return this.jAM6dcNA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.rjljd6i;
        }

        public /* synthetic */ O5Z56VT6(C2.RFQ3AA8 rfq3aa8, boolean z10, String str, long j10, long j11, String str2, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, String str10, C2.GU39Hcg gU39Hcg, String str11, String str12, ChatMessageState chatMessageState, String str13, ComposeList composeList, boolean z13, IMpOqqn iMpOqqn, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())) : rfq3aa8, z10, str, j10, j11, str2, str3, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, str10, (131072 & i10) != 0 ? null : gU39Hcg, str11, str12, chatMessageState, str13, composeList, z13, iMpOqqn, (i10 & 33554432) != 0 ? true : z14);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final C2.HicDZW bsO5Vo;
        public final String c1pvtY;
        public final long dUI84;
        public final String eImdmIyv;
        public final boolean eLbhX59K;
        public final boolean eTQUrp;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final String jAM6dcNA;
        public final Integer mK94T;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final boolean oZ7qYn;
        public final String osx7Pl0E;
        public final boolean oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final String rjljd6i;
        public final ChatMessageState rtsRj;
        public final Long sMxPLer;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public XbU7b(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, String customType, long j11, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, String time, String str5, ChatMessageState messageState, boolean z13, String str6, C2.HicDZW hicDZW, Long l11, String imageUrl, String str7, Integer num, boolean z14) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = customType;
            this.dUI84 = j11;
            this.oZ7qYn = z11;
            this.rjljd6i = uniqueId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = time;
            this.jAM6dcNA = str5;
            this.rtsRj = messageState;
            this.oyaOvpOs = z13;
            this.n84TFkA9 = str6;
            this.bsO5Vo = hicDZW;
            this.sMxPLer = l11;
            this.c1pvtY = imageUrl;
            this.eImdmIyv = str7;
            this.mK94T = num;
            this.eTQUrp = z14;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rjljd6i;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.osx7Pl0E;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && this.eLbhX59K == xbU7b.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && this.ivfTYNl == xbU7b.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E) && this.dUI84 == xbU7b.dUI84 && this.oZ7qYn == xbU7b.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, xbU7b.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, xbU7b.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, xbU7b.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, xbU7b.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, xbU7b.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, xbU7b.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, xbU7b.yxejkub) && this.mTWLV == xbU7b.mTWLV && Intrinsics.areEqual(this.rJCQt16, xbU7b.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, xbU7b.jAM6dcNA) && this.rtsRj == xbU7b.rtsRj && this.oyaOvpOs == xbU7b.oyaOvpOs && Intrinsics.areEqual(this.n84TFkA9, xbU7b.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, xbU7b.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, xbU7b.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, xbU7b.c1pvtY) && Intrinsics.areEqual(this.eImdmIyv, xbU7b.eImdmIyv) && Intrinsics.areEqual(this.mK94T, xbU7b.mK94T) && this.eTQUrp == xbU7b.eTQUrp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + Long.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31;
            String str5 = this.jAM6dcNA;
            int iHashCode7 = (((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.rtsRj.hashCode()) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31;
            String str6 = this.n84TFkA9;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            C2.HicDZW hicDZW = this.bsO5Vo;
            int iHashCode9 = (iHashCode8 + (hicDZW == null ? 0 : hicDZW.hashCode())) * 31;
            Long l11 = this.sMxPLer;
            int iHashCode10 = (((iHashCode9 + (l11 == null ? 0 : l11.hashCode())) * 31) + this.c1pvtY.hashCode()) * 31;
            String str7 = this.eImdmIyv;
            int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
            Integer num = this.mK94T;
            return ((iHashCode11 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.eTQUrp);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final String jAM6dcNA() {
            return this.eImdmIyv;
        }

        public final Integer mTWLV() {
            return this.mK94T;
        }

        public boolean n84TFkA9() {
            return this.oZ7qYn;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final boolean oyaOvpOs() {
            return this.oyaOvpOs;
        }

        public final String q1ORKN() {
            return this.c1pvtY;
        }

        public final Long qLLw0g() {
            return this.sMxPLer;
        }

        public final C2.HicDZW rJCQt16() {
            return this.bsO5Vo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public final String rtsRj() {
            return this.rJCQt16;
        }

        public String toString() {
            return "ImageMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", customType=" + this.osx7Pl0E + ", updatedAt=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", uniqueId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", time=" + this.rJCQt16 + ", localFileUri=" + this.jAM6dcNA + ", messageState=" + this.rtsRj + ", isForwardedMessage=" + this.oyaOvpOs + ", fileName=" + this.n84TFkA9 + ", senderData=" + this.bsO5Vo + ", fileDownloadManagerId=" + this.sMxPLer + ", imageUrl=" + this.c1pvtY + ", thumbnail=" + this.eImdmIyv + ", progress=" + this.mK94T + ", isReplyAllowed=" + this.eTQUrp + ")";
        }

        public final String uTIfLNK0() {
            return this.jAM6dcNA;
        }

        public C2.RFQ3AA8 uYRSwDm() {
            return this.aXYSYCVY;
        }

        public final ChatMessageState yxejkub() {
            return this.rtsRj;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ XbU7b(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, String str3, long j11, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, String str10, String str11, ChatMessageState chatMessageState, boolean z13, String str12, C2.HicDZW hicDZW, Long l11, String str13, String str14, Integer num, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, rfq3aa8, z10, str2, j10, str3, j11, (i10 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? false : z12, str10, str11, chatMessageState, z13, str12, (2097152 & i10) != 0 ? null : hicDZW, (4194304 & i10) != 0 ? null : l11, str13, str14, (33554432 & i10) != 0 ? null : num, (i10 & 67108864) != 0 ? true : z14);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements W7Cnq5 {
        public final C2.RFQ3AA8 aXYSYCVY;
        public final boolean bsO5Vo;
        public final int c1pvtY;
        public final String dUI84;
        public final boolean eImdmIyv;
        public final boolean eLbhX59K;
        public final String eTQUrp;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final ZnYtB8l jAM6dcNA;
        public final boolean mK94T;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final boolean nyeBEo;
        public final boolean oZ7qYn;
        public final long osx7Pl0E;
        public final String oyaOvpOs;
        public final Long q1ORKN;
        public final String qLLw0g;
        public final ChatMessageState rJCQt16;
        public final String rjljd6i;
        public final String rtsRj;
        public final int sMxPLer;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final String yxejkub;
        public final String zDWsfFRp;
        public final String zPJpxWz;

        public N1vNRFSd(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, ChatMessageState messageState, ZnYtB8l messageParams, String time, String str5, String str6, boolean z13, int i10, int i11, boolean z14, boolean z15, String str7, boolean z16) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(messageParams, "messageParams");
            Intrinsics.checkNotNullParameter(time, "time");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = j11;
            this.dUI84 = customType;
            this.oZ7qYn = z11;
            this.rjljd6i = uniqueId;
            this.zPJpxWz = str;
            this.qLLw0g = str2;
            this.q1ORKN = l10;
            this.uTIfLNK0 = str3;
            this.uYRSwDm = date;
            this.yxejkub = str4;
            this.mTWLV = z12;
            this.rJCQt16 = messageState;
            this.jAM6dcNA = messageParams;
            this.rtsRj = time;
            this.oyaOvpOs = str5;
            this.n84TFkA9 = str6;
            this.bsO5Vo = z13;
            this.sMxPLer = i10;
            this.c1pvtY = i11;
            this.eImdmIyv = z14;
            this.mK94T = z15;
            this.eTQUrp = str7;
            this.nyeBEo = z16;
        }

        public static /* synthetic */ N1vNRFSd q1ORKN(N1vNRFSd n1vNRFSd, String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, long j11, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, ChatMessageState chatMessageState, ZnYtB8l znYtB8l, String str10, String str11, String str12, boolean z13, int i10, int i11, boolean z14, boolean z15, String str13, boolean z16, int i12, Object obj) {
            boolean z17;
            String str14;
            String str15 = (i12 & 1) != 0 ? n1vNRFSd.eszJ2B0a : str;
            C2.RFQ3AA8 rfq3aa9 = (i12 & 2) != 0 ? n1vNRFSd.aXYSYCVY : rfq3aa8;
            boolean z18 = (i12 & 4) != 0 ? n1vNRFSd.eLbhX59K : z10;
            String str16 = (i12 & 8) != 0 ? n1vNRFSd.zDWsfFRp : str2;
            long j12 = (i12 & 16) != 0 ? n1vNRFSd.ivfTYNl : j10;
            long j13 = (i12 & 32) != 0 ? n1vNRFSd.osx7Pl0E : j11;
            String str17 = (i12 & 64) != 0 ? n1vNRFSd.dUI84 : str3;
            boolean z19 = (i12 & 128) != 0 ? n1vNRFSd.oZ7qYn : z11;
            String str18 = (i12 & 256) != 0 ? n1vNRFSd.rjljd6i : str4;
            String str19 = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? n1vNRFSd.zPJpxWz : str5;
            String str20 = (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? n1vNRFSd.qLLw0g : str6;
            Long l11 = (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? n1vNRFSd.q1ORKN : l10;
            String str21 = str15;
            String str22 = (i12 & 4096) != 0 ? n1vNRFSd.uTIfLNK0 : str7;
            String str23 = (i12 & 8192) != 0 ? n1vNRFSd.uYRSwDm : str8;
            String str24 = (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? n1vNRFSd.yxejkub : str9;
            boolean z20 = (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? n1vNRFSd.mTWLV : z12;
            ChatMessageState chatMessageState2 = (i12 & 65536) != 0 ? n1vNRFSd.rJCQt16 : chatMessageState;
            ZnYtB8l znYtB8l2 = (i12 & 131072) != 0 ? n1vNRFSd.jAM6dcNA : znYtB8l;
            String str25 = (i12 & 262144) != 0 ? n1vNRFSd.rtsRj : str10;
            String str26 = (i12 & 524288) != 0 ? n1vNRFSd.oyaOvpOs : str11;
            String str27 = (i12 & 1048576) != 0 ? n1vNRFSd.n84TFkA9 : str12;
            boolean z21 = (i12 & 2097152) != 0 ? n1vNRFSd.bsO5Vo : z13;
            int i13 = (i12 & 4194304) != 0 ? n1vNRFSd.sMxPLer : i10;
            int i14 = (i12 & 8388608) != 0 ? n1vNRFSd.c1pvtY : i11;
            boolean z22 = (i12 & 16777216) != 0 ? n1vNRFSd.eImdmIyv : z14;
            boolean z23 = (i12 & 33554432) != 0 ? n1vNRFSd.mK94T : z15;
            String str28 = (i12 & 67108864) != 0 ? n1vNRFSd.eTQUrp : str13;
            if ((i12 & 134217728) != 0) {
                str14 = str28;
                z17 = n1vNRFSd.nyeBEo;
            } else {
                z17 = z16;
                str14 = str28;
            }
            return n1vNRFSd.qLLw0g(str21, rfq3aa9, z18, str16, j12, j13, str17, z19, str18, str19, str20, l11, str22, str23, str24, z20, chatMessageState2, znYtB8l2, str25, str26, str27, z21, i13, i14, z22, z23, str14, z17);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rjljd6i;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && this.eLbhX59K == n1vNRFSd.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) && this.ivfTYNl == n1vNRFSd.ivfTYNl && this.osx7Pl0E == n1vNRFSd.osx7Pl0E && Intrinsics.areEqual(this.dUI84, n1vNRFSd.dUI84) && this.oZ7qYn == n1vNRFSd.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, n1vNRFSd.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, n1vNRFSd.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, n1vNRFSd.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, n1vNRFSd.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, n1vNRFSd.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, n1vNRFSd.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, n1vNRFSd.yxejkub) && this.mTWLV == n1vNRFSd.mTWLV && this.rJCQt16 == n1vNRFSd.rJCQt16 && Intrinsics.areEqual(this.jAM6dcNA, n1vNRFSd.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, n1vNRFSd.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, n1vNRFSd.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, n1vNRFSd.n84TFkA9) && this.bsO5Vo == n1vNRFSd.bsO5Vo && this.sMxPLer == n1vNRFSd.sMxPLer && this.c1pvtY == n1vNRFSd.c1pvtY && this.eImdmIyv == n1vNRFSd.eImdmIyv && this.mK94T == n1vNRFSd.mK94T && Intrinsics.areEqual(this.eTQUrp, n1vNRFSd.eTQUrp) && this.nyeBEo == n1vNRFSd.nyeBEo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + Long.hashCode(this.osx7Pl0E)) * 31) + this.dUI84.hashCode()) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31;
            String str = this.zPJpxWz;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.qLLw0g;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.q1ORKN;
            int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.uTIfLNK0;
            int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.uYRSwDm.hashCode()) * 31;
            String str4 = this.yxejkub;
            int iHashCode6 = (((((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31) + this.jAM6dcNA.hashCode()) * 31) + this.rtsRj.hashCode()) * 31;
            String str5 = this.oyaOvpOs;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.n84TFkA9;
            int iHashCode8 = (((((((((((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.bsO5Vo)) * 31) + Integer.hashCode(this.sMxPLer)) * 31) + Integer.hashCode(this.c1pvtY)) * 31) + Boolean.hashCode(this.eImdmIyv)) * 31) + Boolean.hashCode(this.mK94T)) * 31;
            String str7 = this.eTQUrp;
            return ((iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31) + Boolean.hashCode(this.nyeBEo);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final String jAM6dcNA() {
            return this.rtsRj;
        }

        public final int mTWLV() {
            return this.c1pvtY;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.yxejkub;
        }

        public final boolean oyaOvpOs() {
            return this.eImdmIyv;
        }

        public final N1vNRFSd qLLw0g(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, long j11, String customType, boolean z11, String uniqueId, String str, String str2, Long l10, String str3, String date, String str4, boolean z12, ChatMessageState messageState, ZnYtB8l messageParams, String time, String str5, String str6, boolean z13, int i10, int i11, boolean z14, boolean z15, String str7, boolean z16) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(messageParams, "messageParams");
            Intrinsics.checkNotNullParameter(time, "time");
            return new N1vNRFSd(messageId, message, z10, senderId, j10, j11, customType, z11, uniqueId, str, str2, l10, str3, date, str4, z12, messageState, messageParams, time, str5, str6, z13, i10, i11, z14, z15, str7, z16);
        }

        public final boolean rJCQt16() {
            return this.bsO5Vo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.mTWLV;
        }

        public final boolean rtsRj() {
            return this.mK94T;
        }

        public String toString() {
            return "GenericMessage(messageId=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isSender=" + this.eLbhX59K + ", senderId=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ", updatedAt=" + this.osx7Pl0E + ", customType=" + this.dUI84 + ", isSelected=" + this.oZ7qYn + ", uniqueId=" + this.rjljd6i + ", bck=" + this.zPJpxWz + ", bcv=" + this.qLLw0g + ", ptt=" + this.q1ORKN + ", rawStatus=" + this.uTIfLNK0 + ", date=" + this.uYRSwDm + ", campaignId=" + this.yxejkub + ", readEngageEvent=" + this.mTWLV + ", messageState=" + this.rJCQt16 + ", messageParams=" + this.jAM6dcNA + ", time=" + this.rtsRj + ", previewText=" + this.oyaOvpOs + ", replyContent=" + this.n84TFkA9 + ", showCTAAnimation=" + this.bsO5Vo + ", ctaAnimationStatus=" + this.sMxPLer + ", shimmerAnimationCount=" + this.c1pvtY + ", isReferral=" + this.eImdmIyv + ", isMapperSeedingMessage=" + this.mK94T + ", mapperInfoType=" + this.eTQUrp + ", isReplyAllowed=" + this.nyeBEo + ")";
        }

        public final int uTIfLNK0() {
            return this.sMxPLer;
        }

        public final String uYRSwDm() {
            return this.eTQUrp;
        }

        public final ZnYtB8l yxejkub() {
            return this.jAM6dcNA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ N1vNRFSd(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, long j11, String str3, boolean z11, String str4, String str5, String str6, Long l10, String str7, String str8, String str9, boolean z12, ChatMessageState chatMessageState, ZnYtB8l znYtB8l, String str10, String str11, String str12, boolean z13, int i10, int i11, boolean z14, boolean z15, String str13, boolean z16, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, rfq3aa8, z10, str2, j10, j11, str3, (i12 & 128) != 0 ? false : z11, str4, str5, str6, l10, str7, str8, (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i12) != 0 ? false : z12, chatMessageState, znYtB8l, str10, (524288 & i12) != 0 ? null : str11, (1048576 & i12) != 0 ? null : str12, (2097152 & i12) != 0 ? false : z13, (4194304 & i12) != 0 ? 0 : i10, (8388608 & i12) != 0 ? 0 : i11, z14, (33554432 & i12) != 0 ? false : z15, (67108864 & i12) != 0 ? null : str13, (i12 & 134217728) != 0 ? true : z16);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements VVpVRy {
        public final String aXYSYCVY;
        public final String bsO5Vo;
        public final boolean c1pvtY;
        public final String dUI84;
        public final boolean eImdmIyv;
        public final String eLbhX59K;
        public final int eTQUrp;
        public final String eszJ2B0a;
        public final boolean fk0tr;
        public final SplitStatus gA0EO;
        public final MessagePaymentStatus ivfTYNl;
        public final String jAM6dcNA;
        public final String jdF33N;
        public final double mK94T;
        public final String mTWLV;
        public final String n84TFkA9;
        public final boolean nyeBEo;
        public final long oZ7qYn;
        public final String osx7Pl0E;
        public final String oyaOvpOs;
        public final String q1ORKN;
        public final boolean qLLw0g;
        public final String rJCQt16;
        public final long rjljd6i;
        public final Long rtsRj;
        public final String sMxPLer;
        public final String uTIfLNK0;
        public final String uYRSwDm;
        public final SplitStatus wtGiK9b;
        public final boolean yxejkub;
        public final RkdvoZ zDWsfFRp;
        public final C2.RFQ3AA8 zPJpxWz;

        public Gyx10a(String messageId, String description, String time, RkdvoZ rkdvoZ, MessagePaymentStatus messagePaymentStatus, String str, String senderPreviewText, long j10, long j11, C2.RFQ3AA8 message, boolean z10, String senderId, String title, String customType, boolean z11, String uniqueId, String str2, String str3, Long l10, String str4, String date, String channelUrl, String str5, boolean z12, boolean z13, double d10, int i10, boolean z14, SplitStatus paidStatus, String displayAmount, SplitStatus status, boolean z15) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(paidStatus, "paidStatus");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(status, "status");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = description;
            this.eLbhX59K = time;
            this.zDWsfFRp = rkdvoZ;
            this.ivfTYNl = messagePaymentStatus;
            this.osx7Pl0E = str;
            this.dUI84 = senderPreviewText;
            this.oZ7qYn = j10;
            this.rjljd6i = j11;
            this.zPJpxWz = message;
            this.qLLw0g = z10;
            this.q1ORKN = senderId;
            this.uTIfLNK0 = title;
            this.uYRSwDm = customType;
            this.yxejkub = z11;
            this.mTWLV = uniqueId;
            this.rJCQt16 = str2;
            this.jAM6dcNA = str3;
            this.rtsRj = l10;
            this.oyaOvpOs = str4;
            this.n84TFkA9 = date;
            this.bsO5Vo = channelUrl;
            this.sMxPLer = str5;
            this.c1pvtY = z12;
            this.eImdmIyv = z13;
            this.mK94T = d10;
            this.eTQUrp = i10;
            this.nyeBEo = z14;
            this.wtGiK9b = paidStatus;
            this.jdF33N = displayAmount;
            this.gA0EO = status;
            this.fk0tr = z15;
        }

        public static /* synthetic */ Gyx10a q1ORKN(Gyx10a gyx10a, String str, String str2, String str3, RkdvoZ rkdvoZ, MessagePaymentStatus messagePaymentStatus, String str4, String str5, long j10, long j11, C2.RFQ3AA8 rfq3aa8, boolean z10, String str6, String str7, String str8, boolean z11, String str9, String str10, String str11, Long l10, String str12, String str13, String str14, String str15, boolean z12, boolean z13, double d10, int i10, boolean z14, SplitStatus splitStatus, String str16, SplitStatus splitStatus2, boolean z15, int i11, Object obj) {
            boolean z16;
            SplitStatus splitStatus3;
            String str17 = (i11 & 1) != 0 ? gyx10a.eszJ2B0a : str;
            String str18 = (i11 & 2) != 0 ? gyx10a.aXYSYCVY : str2;
            String str19 = (i11 & 4) != 0 ? gyx10a.eLbhX59K : str3;
            RkdvoZ rkdvoZ2 = (i11 & 8) != 0 ? gyx10a.zDWsfFRp : rkdvoZ;
            MessagePaymentStatus messagePaymentStatus2 = (i11 & 16) != 0 ? gyx10a.ivfTYNl : messagePaymentStatus;
            String str20 = (i11 & 32) != 0 ? gyx10a.osx7Pl0E : str4;
            String str21 = (i11 & 64) != 0 ? gyx10a.dUI84 : str5;
            long j12 = (i11 & 128) != 0 ? gyx10a.oZ7qYn : j10;
            long j13 = (i11 & 256) != 0 ? gyx10a.rjljd6i : j11;
            C2.RFQ3AA8 rfq3aa9 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? gyx10a.zPJpxWz : rfq3aa8;
            boolean z17 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? gyx10a.qLLw0g : z10;
            String str22 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? gyx10a.q1ORKN : str6;
            String str23 = str17;
            String str24 = (i11 & 4096) != 0 ? gyx10a.uTIfLNK0 : str7;
            String str25 = (i11 & 8192) != 0 ? gyx10a.uYRSwDm : str8;
            boolean z18 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? gyx10a.yxejkub : z11;
            String str26 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? gyx10a.mTWLV : str9;
            String str27 = (i11 & 65536) != 0 ? gyx10a.rJCQt16 : str10;
            String str28 = (i11 & 131072) != 0 ? gyx10a.jAM6dcNA : str11;
            Long l11 = (i11 & 262144) != 0 ? gyx10a.rtsRj : l10;
            String str29 = (i11 & 524288) != 0 ? gyx10a.oyaOvpOs : str12;
            String str30 = (i11 & 1048576) != 0 ? gyx10a.n84TFkA9 : str13;
            String str31 = (i11 & 2097152) != 0 ? gyx10a.bsO5Vo : str14;
            String str32 = (i11 & 4194304) != 0 ? gyx10a.sMxPLer : str15;
            boolean z19 = (i11 & 8388608) != 0 ? gyx10a.c1pvtY : z12;
            boolean z20 = (i11 & 16777216) != 0 ? gyx10a.eImdmIyv : z13;
            boolean z21 = z18;
            double d11 = (i11 & 33554432) != 0 ? gyx10a.mK94T : d10;
            int i12 = (i11 & 67108864) != 0 ? gyx10a.eTQUrp : i10;
            boolean z22 = (i11 & 134217728) != 0 ? gyx10a.nyeBEo : z14;
            int i13 = i12;
            SplitStatus splitStatus4 = (i11 & 268435456) != 0 ? gyx10a.wtGiK9b : splitStatus;
            String str33 = (i11 & 536870912) != 0 ? gyx10a.jdF33N : str16;
            SplitStatus splitStatus5 = (i11 & 1073741824) != 0 ? gyx10a.gA0EO : splitStatus2;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                splitStatus3 = splitStatus5;
                z16 = gyx10a.fk0tr;
            } else {
                z16 = z15;
                splitStatus3 = splitStatus5;
            }
            return gyx10a.qLLw0g(str23, str18, str19, rkdvoZ2, messagePaymentStatus2, str20, str21, j12, j13, rfq3aa9, z17, str22, str24, str25, z21, str26, str27, str28, l11, str29, str30, str31, str32, z19, z20, d11, i13, z22, splitStatus4, str33, splitStatus3, z16);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.mTWLV;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy, com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.qLLw0g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Gyx10a)) {
                return false;
            }
            Gyx10a gyx10a = (Gyx10a) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, gyx10a.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gyx10a.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gyx10a.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, gyx10a.zDWsfFRp) && this.ivfTYNl == gyx10a.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, gyx10a.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, gyx10a.dUI84) && this.oZ7qYn == gyx10a.oZ7qYn && this.rjljd6i == gyx10a.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, gyx10a.zPJpxWz) && this.qLLw0g == gyx10a.qLLw0g && Intrinsics.areEqual(this.q1ORKN, gyx10a.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, gyx10a.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, gyx10a.uYRSwDm) && this.yxejkub == gyx10a.yxejkub && Intrinsics.areEqual(this.mTWLV, gyx10a.mTWLV) && Intrinsics.areEqual(this.rJCQt16, gyx10a.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, gyx10a.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, gyx10a.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, gyx10a.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, gyx10a.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, gyx10a.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, gyx10a.sMxPLer) && this.c1pvtY == gyx10a.c1pvtY && this.eImdmIyv == gyx10a.eImdmIyv && Double.compare(this.mK94T, gyx10a.mK94T) == 0 && this.eTQUrp == gyx10a.eTQUrp && this.nyeBEo == gyx10a.nyeBEo && this.wtGiK9b == gyx10a.wtGiK9b && Intrinsics.areEqual(this.jdF33N, gyx10a.jdF33N) && this.gA0EO == gyx10a.gA0EO && this.fk0tr == gyx10a.fk0tr;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.oZ7qYn;
        }

        public int hashCode() {
            int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
            RkdvoZ rkdvoZ = this.zDWsfFRp;
            int iHashCode2 = (iHashCode + (rkdvoZ == null ? 0 : rkdvoZ.hashCode())) * 31;
            MessagePaymentStatus messagePaymentStatus = this.ivfTYNl;
            int iHashCode3 = (iHashCode2 + (messagePaymentStatus == null ? 0 : messagePaymentStatus.hashCode())) * 31;
            String str = this.osx7Pl0E;
            int iHashCode4 = (((((((((((((((((((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.dUI84.hashCode()) * 31) + Long.hashCode(this.oZ7qYn)) * 31) + Long.hashCode(this.rjljd6i)) * 31) + this.zPJpxWz.hashCode()) * 31) + Boolean.hashCode(this.qLLw0g)) * 31) + this.q1ORKN.hashCode()) * 31) + this.uTIfLNK0.hashCode()) * 31) + this.uYRSwDm.hashCode()) * 31) + Boolean.hashCode(this.yxejkub)) * 31) + this.mTWLV.hashCode()) * 31;
            String str2 = this.rJCQt16;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.jAM6dcNA;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l10 = this.rtsRj;
            int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str4 = this.oyaOvpOs;
            int iHashCode8 = (((((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.n84TFkA9.hashCode()) * 31) + this.bsO5Vo.hashCode()) * 31;
            String str5 = this.sMxPLer;
            return ((((((((((((((((((iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.c1pvtY)) * 31) + Boolean.hashCode(this.eImdmIyv)) * 31) + Double.hashCode(this.mK94T)) * 31) + Integer.hashCode(this.eTQUrp)) * 31) + Boolean.hashCode(this.nyeBEo)) * 31) + this.wtGiK9b.hashCode()) * 31) + this.jdF33N.hashCode()) * 31) + this.gA0EO.hashCode()) * 31) + Boolean.hashCode(this.fk0tr);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.q1ORKN;
        }

        public String jAM6dcNA() {
            return this.eLbhX59K;
        }

        public MessagePaymentStatus mTWLV() {
            return this.ivfTYNl;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.n84TFkA9;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.sMxPLer;
        }

        public final Gyx10a qLLw0g(String messageId, String description, String time, RkdvoZ rkdvoZ, MessagePaymentStatus messagePaymentStatus, String str, String senderPreviewText, long j10, long j11, C2.RFQ3AA8 message, boolean z10, String senderId, String title, String customType, boolean z11, String uniqueId, String str2, String str3, Long l10, String str4, String date, String channelUrl, String str5, boolean z12, boolean z13, double d10, int i10, boolean z14, SplitStatus paidStatus, String displayAmount, SplitStatus status, boolean z15) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(paidStatus, "paidStatus");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(status, "status");
            return new Gyx10a(messageId, description, time, rkdvoZ, messagePaymentStatus, str, senderPreviewText, j10, j11, message, z10, senderId, title, customType, z11, uniqueId, str2, str3, l10, str4, date, channelUrl, str5, z12, z13, d10, i10, z14, paidStatus, displayAmount, status, z15);
        }

        public boolean rJCQt16() {
            return this.eImdmIyv;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.c1pvtY;
        }

        public String rtsRj() {
            return this.uTIfLNK0;
        }

        public String toString() {
            return "SplitMessageOther(messageId=" + this.eszJ2B0a + ", description=" + this.aXYSYCVY + ", time=" + this.eLbhX59K + ", bean=" + this.zDWsfFRp + ", paymentStatus=" + this.ivfTYNl + ", receiverPreviewText=" + this.osx7Pl0E + ", senderPreviewText=" + this.dUI84 + ", timestamp=" + this.oZ7qYn + ", updatedAt=" + this.rjljd6i + ", message=" + this.zPJpxWz + ", isSender=" + this.qLLw0g + ", senderId=" + this.q1ORKN + ", title=" + this.uTIfLNK0 + ", customType=" + this.uYRSwDm + ", isSelected=" + this.yxejkub + ", uniqueId=" + this.mTWLV + ", bck=" + this.rJCQt16 + ", bcv=" + this.jAM6dcNA + ", ptt=" + this.rtsRj + ", rawStatus=" + this.oyaOvpOs + ", date=" + this.n84TFkA9 + ", channelUrl=" + this.bsO5Vo + ", campaignId=" + this.sMxPLer + ", readEngageEvent=" + this.c1pvtY + ", showPayCta=" + this.eImdmIyv + ", memberAmount=" + this.mK94T + ", amountSize=" + this.eTQUrp + ", isLocallyMarkedAsPaid=" + this.nyeBEo + ", paidStatus=" + this.wtGiK9b + ", displayAmount=" + this.jdF33N + ", status=" + this.gA0EO + ", isReplyAllowed=" + this.fk0tr + ")";
        }

        public final int uTIfLNK0() {
            return this.eTQUrp;
        }

        public final double uYRSwDm() {
            return this.mK94T;
        }

        public final SplitStatus yxejkub() {
            return this.wtGiK9b;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy
        public RkdvoZ zDWsfFRp() {
            return this.zDWsfFRp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ Gyx10a(String str, String str2, String str3, RkdvoZ rkdvoZ, MessagePaymentStatus messagePaymentStatus, String str4, String str5, long j10, long j11, C2.RFQ3AA8 rfq3aa8, boolean z10, String str6, String str7, String str8, boolean z11, String str9, String str10, String str11, Long l10, String str12, String str13, String str14, String str15, boolean z12, boolean z13, double d10, int i10, boolean z14, SplitStatus splitStatus, String str16, SplitStatus splitStatus2, boolean z15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? "" : str2, str3, (i11 & 8) != 0 ? null : rkdvoZ, (i11 & 16) != 0 ? MessagePaymentStatus.IDLE : messagePaymentStatus, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? "" : str5, j10, j11, rfq3aa8, z10, str6, str7, str8, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z11, str9, str10, str11, l10, str12, str13, str14, (4194304 & i11) != 0 ? null : str15, (8388608 & i11) != 0 ? false : z12, z13, (33554432 & i11) != 0 ? 0.0d : d10, i10, (134217728 & i11) != 0 ? false : z14, (268435456 & i11) != 0 ? SplitStatus.PENDING : splitStatus, (536870912 & i11) != 0 ? "" : str16, splitStatus2, (i11 & Integer.MIN_VALUE) != 0 ? true : z15);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa implements VVpVRy {
        public final String aXYSYCVY;
        public final String bsO5Vo;
        public final String c1pvtY;
        public final String dUI84;
        public final boolean eImdmIyv;
        public final String eLbhX59K;
        public final String eTQUrp;
        public final String eszJ2B0a;
        public final boolean fk0tr;
        public final double gA0EO;
        public final MessagePaymentStatus ivfTYNl;
        public final String jAM6dcNA;
        public final SplitStatus jdF33N;
        public final int mK94T;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final SplitStatus nyeBEo;
        public final long oZ7qYn;
        public final String osx7Pl0E;
        public final Long oyaOvpOs;
        public final String q1ORKN;
        public final boolean qLLw0g;
        public final String rJCQt16;
        public final long rjljd6i;
        public final String rtsRj;
        public final String sMxPLer;
        public final boolean uTIfLNK0;
        public final String uYRSwDm;
        public final boolean wtGiK9b;
        public final String yxejkub;
        public final RkdvoZ zDWsfFRp;
        public final C2.RFQ3AA8 zPJpxWz;

        public SFMiYa(String messageId, String description, String time, RkdvoZ rkdvoZ, MessagePaymentStatus messagePaymentStatus, String str, String senderPreviewText, long j10, long j11, C2.RFQ3AA8 message, boolean z10, String senderId, boolean z11, String title, String customType, boolean z12, String uniqueId, String str2, String str3, Long l10, String str4, String date, String channelUrl, String str5, boolean z13, int i10, String displayAmount, SplitStatus status, boolean z14, SplitStatus paidStatus, double d10, boolean z15) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(paidStatus, "paidStatus");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = description;
            this.eLbhX59K = time;
            this.zDWsfFRp = rkdvoZ;
            this.ivfTYNl = messagePaymentStatus;
            this.osx7Pl0E = str;
            this.dUI84 = senderPreviewText;
            this.oZ7qYn = j10;
            this.rjljd6i = j11;
            this.zPJpxWz = message;
            this.qLLw0g = z10;
            this.q1ORKN = senderId;
            this.uTIfLNK0 = z11;
            this.uYRSwDm = title;
            this.yxejkub = customType;
            this.mTWLV = z12;
            this.rJCQt16 = uniqueId;
            this.jAM6dcNA = str2;
            this.rtsRj = str3;
            this.oyaOvpOs = l10;
            this.n84TFkA9 = str4;
            this.bsO5Vo = date;
            this.sMxPLer = channelUrl;
            this.c1pvtY = str5;
            this.eImdmIyv = z13;
            this.mK94T = i10;
            this.eTQUrp = displayAmount;
            this.nyeBEo = status;
            this.wtGiK9b = z14;
            this.jdF33N = paidStatus;
            this.gA0EO = d10;
            this.fk0tr = z15;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rJCQt16;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.yxejkub;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy, com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.qLLw0g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SFMiYa)) {
                return false;
            }
            SFMiYa sFMiYa = (SFMiYa) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, sFMiYa.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, sFMiYa.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, sFMiYa.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, sFMiYa.zDWsfFRp) && this.ivfTYNl == sFMiYa.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, sFMiYa.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, sFMiYa.dUI84) && this.oZ7qYn == sFMiYa.oZ7qYn && this.rjljd6i == sFMiYa.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, sFMiYa.zPJpxWz) && this.qLLw0g == sFMiYa.qLLw0g && Intrinsics.areEqual(this.q1ORKN, sFMiYa.q1ORKN) && this.uTIfLNK0 == sFMiYa.uTIfLNK0 && Intrinsics.areEqual(this.uYRSwDm, sFMiYa.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, sFMiYa.yxejkub) && this.mTWLV == sFMiYa.mTWLV && Intrinsics.areEqual(this.rJCQt16, sFMiYa.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, sFMiYa.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, sFMiYa.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, sFMiYa.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, sFMiYa.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, sFMiYa.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, sFMiYa.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, sFMiYa.c1pvtY) && this.eImdmIyv == sFMiYa.eImdmIyv && this.mK94T == sFMiYa.mK94T && Intrinsics.areEqual(this.eTQUrp, sFMiYa.eTQUrp) && this.nyeBEo == sFMiYa.nyeBEo && this.wtGiK9b == sFMiYa.wtGiK9b && this.jdF33N == sFMiYa.jdF33N && Double.compare(this.gA0EO, sFMiYa.gA0EO) == 0 && this.fk0tr == sFMiYa.fk0tr;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.oZ7qYn;
        }

        public int hashCode() {
            int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
            RkdvoZ rkdvoZ = this.zDWsfFRp;
            int iHashCode2 = (iHashCode + (rkdvoZ == null ? 0 : rkdvoZ.hashCode())) * 31;
            MessagePaymentStatus messagePaymentStatus = this.ivfTYNl;
            int iHashCode3 = (iHashCode2 + (messagePaymentStatus == null ? 0 : messagePaymentStatus.hashCode())) * 31;
            String str = this.osx7Pl0E;
            int iHashCode4 = (((((((((((((((((((((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.dUI84.hashCode()) * 31) + Long.hashCode(this.oZ7qYn)) * 31) + Long.hashCode(this.rjljd6i)) * 31) + this.zPJpxWz.hashCode()) * 31) + Boolean.hashCode(this.qLLw0g)) * 31) + this.q1ORKN.hashCode()) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 31) + this.uYRSwDm.hashCode()) * 31) + this.yxejkub.hashCode()) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31;
            String str2 = this.jAM6dcNA;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.rtsRj;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l10 = this.oyaOvpOs;
            int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str4 = this.n84TFkA9;
            int iHashCode8 = (((((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.bsO5Vo.hashCode()) * 31) + this.sMxPLer.hashCode()) * 31;
            String str5 = this.c1pvtY;
            return ((((((((((((((((iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.eImdmIyv)) * 31) + Integer.hashCode(this.mK94T)) * 31) + this.eTQUrp.hashCode()) * 31) + this.nyeBEo.hashCode()) * 31) + Boolean.hashCode(this.wtGiK9b)) * 31) + this.jdF33N.hashCode()) * 31) + Double.hashCode(this.gA0EO)) * 31) + Boolean.hashCode(this.fk0tr);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.q1ORKN;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.bsO5Vo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.c1pvtY;
        }

        public final double q1ORKN() {
            return this.gA0EO;
        }

        public final int qLLw0g() {
            return this.mK94T;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.eImdmIyv;
        }

        public String toString() {
            return "SplitMessageDeactivated(messageId=" + this.eszJ2B0a + ", description=" + this.aXYSYCVY + ", time=" + this.eLbhX59K + ", bean=" + this.zDWsfFRp + ", paymentStatus=" + this.ivfTYNl + ", receiverPreviewText=" + this.osx7Pl0E + ", senderPreviewText=" + this.dUI84 + ", timestamp=" + this.oZ7qYn + ", updatedAt=" + this.rjljd6i + ", message=" + this.zPJpxWz + ", isSender=" + this.qLLw0g + ", senderId=" + this.q1ORKN + ", showPayCta=" + this.uTIfLNK0 + ", title=" + this.uYRSwDm + ", customType=" + this.yxejkub + ", isSelected=" + this.mTWLV + ", uniqueId=" + this.rJCQt16 + ", bck=" + this.jAM6dcNA + ", bcv=" + this.rtsRj + ", ptt=" + this.oyaOvpOs + ", rawStatus=" + this.n84TFkA9 + ", date=" + this.bsO5Vo + ", channelUrl=" + this.sMxPLer + ", campaignId=" + this.c1pvtY + ", readEngageEvent=" + this.eImdmIyv + ", amountSize=" + this.mK94T + ", displayAmount=" + this.eTQUrp + ", status=" + this.nyeBEo + ", isLocallyMarkedAsPaid=" + this.wtGiK9b + ", paidStatus=" + this.jdF33N + ", memberAmount=" + this.gA0EO + ", isReplyAllowed=" + this.fk0tr + ")";
        }

        public String uTIfLNK0() {
            return this.eLbhX59K;
        }

        public String uYRSwDm() {
            return this.uYRSwDm;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy
        public RkdvoZ zDWsfFRp() {
            return this.zDWsfFRp;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ SFMiYa(String str, String str2, String str3, RkdvoZ rkdvoZ, MessagePaymentStatus messagePaymentStatus, String str4, String str5, long j10, long j11, C2.RFQ3AA8 rfq3aa8, boolean z10, String str6, boolean z11, String str7, String str8, boolean z12, String str9, String str10, String str11, Long l10, String str12, String str13, String str14, String str15, boolean z13, int i10, String str16, SplitStatus splitStatus, boolean z14, SplitStatus splitStatus2, double d10, boolean z15, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? "" : str2, str3, (i11 & 8) != 0 ? null : rkdvoZ, (i11 & 16) != 0 ? MessagePaymentStatus.IDLE : messagePaymentStatus, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? "" : str5, j10, j11, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())) : rfq3aa8, z10, str6, z11, str7, str8, (32768 & i11) != 0 ? false : z12, str9, str10, str11, l10, str12, str13, str14, (8388608 & i11) != 0 ? null : str15, (16777216 & i11) != 0 ? false : z13, i10, (67108864 & i11) != 0 ? "" : str16, splitStatus, (268435456 & i11) != 0 ? false : z14, (536870912 & i11) != 0 ? SplitStatus.PENDING : splitStatus2, (1073741824 & i11) != 0 ? 0.0d : d10, (i11 & Integer.MIN_VALUE) != 0 ? true : z15);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements VVpVRy {
        public final String aXYSYCVY;
        public final String bsO5Vo;
        public final String c1pvtY;
        public final boolean ceTXybVl;
        public final long dUI84;
        public final boolean eImdmIyv;
        public final RkdvoZ eLbhX59K;
        public final String eTQUrp;
        public final boolean egsKh;
        public final String eszJ2B0a;
        public final SplitStatus fk0tr;
        public final boolean gA0EO;
        public final String ivfTYNl;
        public final String jAM6dcNA;
        public final String jdF33N;
        public final int mK94T;
        public final boolean mTWLV;
        public final String n84TFkA9;
        public final SplitStatus nyeBEo;
        public final long oZ7qYn;
        public final String osx7Pl0E;
        public final Long oyaOvpOs;
        public final String q1ORKN;
        public final String qLLw0g;
        public final String rJCQt16;
        public final C2.RFQ3AA8 rjljd6i;
        public final String rtsRj;
        public final String sMxPLer;
        public final boolean uTIfLNK0;
        public final String uYRSwDm;
        public final ChatMessageState wtGiK9b;
        public final String yxejkub;
        public final double z3luKc;
        public final MessagePaymentStatus zDWsfFRp;
        public final boolean zPJpxWz;

        public U080F(String messageId, String time, RkdvoZ rkdvoZ, MessagePaymentStatus messagePaymentStatus, String str, String senderPreviewText, long j10, long j11, C2.RFQ3AA8 message, boolean z10, String senderId, String description, boolean z11, String title, String customType, boolean z12, String uniqueId, String str2, String str3, Long l10, String str4, String date, String channelUrl, String str5, boolean z13, int i10, String displayAmount, SplitStatus status, ChatMessageState messageState, String splitProgress, boolean z14, SplitStatus paidStatus, double d10, boolean z15, boolean z16) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(splitProgress, "splitProgress");
            Intrinsics.checkNotNullParameter(paidStatus, "paidStatus");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = time;
            this.eLbhX59K = rkdvoZ;
            this.zDWsfFRp = messagePaymentStatus;
            this.ivfTYNl = str;
            this.osx7Pl0E = senderPreviewText;
            this.dUI84 = j10;
            this.oZ7qYn = j11;
            this.rjljd6i = message;
            this.zPJpxWz = z10;
            this.qLLw0g = senderId;
            this.q1ORKN = description;
            this.uTIfLNK0 = z11;
            this.uYRSwDm = title;
            this.yxejkub = customType;
            this.mTWLV = z12;
            this.rJCQt16 = uniqueId;
            this.jAM6dcNA = str2;
            this.rtsRj = str3;
            this.oyaOvpOs = l10;
            this.n84TFkA9 = str4;
            this.bsO5Vo = date;
            this.sMxPLer = channelUrl;
            this.c1pvtY = str5;
            this.eImdmIyv = z13;
            this.mK94T = i10;
            this.eTQUrp = displayAmount;
            this.nyeBEo = status;
            this.wtGiK9b = messageState;
            this.jdF33N = splitProgress;
            this.gA0EO = z14;
            this.fk0tr = paidStatus;
            this.z3luKc = d10;
            this.egsKh = z15;
            this.ceTXybVl = z16;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.rJCQt16;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.yxejkub;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy, com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.zPJpxWz;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof U080F)) {
                return false;
            }
            U080F u080f = (U080F) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, u080f.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, u080f.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, u080f.eLbhX59K) && this.zDWsfFRp == u080f.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, u080f.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, u080f.osx7Pl0E) && this.dUI84 == u080f.dUI84 && this.oZ7qYn == u080f.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, u080f.rjljd6i) && this.zPJpxWz == u080f.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, u080f.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, u080f.q1ORKN) && this.uTIfLNK0 == u080f.uTIfLNK0 && Intrinsics.areEqual(this.uYRSwDm, u080f.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, u080f.yxejkub) && this.mTWLV == u080f.mTWLV && Intrinsics.areEqual(this.rJCQt16, u080f.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, u080f.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, u080f.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, u080f.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, u080f.n84TFkA9) && Intrinsics.areEqual(this.bsO5Vo, u080f.bsO5Vo) && Intrinsics.areEqual(this.sMxPLer, u080f.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, u080f.c1pvtY) && this.eImdmIyv == u080f.eImdmIyv && this.mK94T == u080f.mK94T && Intrinsics.areEqual(this.eTQUrp, u080f.eTQUrp) && this.nyeBEo == u080f.nyeBEo && this.wtGiK9b == u080f.wtGiK9b && Intrinsics.areEqual(this.jdF33N, u080f.jdF33N) && this.gA0EO == u080f.gA0EO && this.fk0tr == u080f.fk0tr && Double.compare(this.z3luKc, u080f.z3luKc) == 0 && this.egsKh == u080f.egsKh && this.ceTXybVl == u080f.ceTXybVl;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.dUI84;
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
            RkdvoZ rkdvoZ = this.eLbhX59K;
            int iHashCode2 = (iHashCode + (rkdvoZ == null ? 0 : rkdvoZ.hashCode())) * 31;
            MessagePaymentStatus messagePaymentStatus = this.zDWsfFRp;
            int iHashCode3 = (iHashCode2 + (messagePaymentStatus == null ? 0 : messagePaymentStatus.hashCode())) * 31;
            String str = this.ivfTYNl;
            int iHashCode4 = (((((((((((((((((((((((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.osx7Pl0E.hashCode()) * 31) + Long.hashCode(this.dUI84)) * 31) + Long.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + this.qLLw0g.hashCode()) * 31) + this.q1ORKN.hashCode()) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 31) + this.uYRSwDm.hashCode()) * 31) + this.yxejkub.hashCode()) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + this.rJCQt16.hashCode()) * 31;
            String str2 = this.jAM6dcNA;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.rtsRj;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l10 = this.oyaOvpOs;
            int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str4 = this.n84TFkA9;
            int iHashCode8 = (((((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.bsO5Vo.hashCode()) * 31) + this.sMxPLer.hashCode()) * 31;
            String str5 = this.c1pvtY;
            return ((((((((((((((((((((((iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.eImdmIyv)) * 31) + Integer.hashCode(this.mK94T)) * 31) + this.eTQUrp.hashCode()) * 31) + this.nyeBEo.hashCode()) * 31) + this.wtGiK9b.hashCode()) * 31) + this.jdF33N.hashCode()) * 31) + Boolean.hashCode(this.gA0EO)) * 31) + this.fk0tr.hashCode()) * 31) + Double.hashCode(this.z3luKc)) * 31) + Boolean.hashCode(this.egsKh)) * 31) + Boolean.hashCode(this.ceTXybVl);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.qLLw0g;
        }

        public String jAM6dcNA() {
            return this.uYRSwDm;
        }

        public final SplitStatus mTWLV() {
            return this.nyeBEo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.bsO5Vo;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.c1pvtY;
        }

        public final double q1ORKN() {
            return this.z3luKc;
        }

        public final int qLLw0g() {
            return this.mK94T;
        }

        public String rJCQt16() {
            return this.aXYSYCVY;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.eImdmIyv;
        }

        public String toString() {
            return "SplitMessageMe(messageId=" + this.eszJ2B0a + ", time=" + this.aXYSYCVY + ", bean=" + this.eLbhX59K + ", paymentStatus=" + this.zDWsfFRp + ", receiverPreviewText=" + this.ivfTYNl + ", senderPreviewText=" + this.osx7Pl0E + ", timestamp=" + this.dUI84 + ", updatedAt=" + this.oZ7qYn + ", message=" + this.rjljd6i + ", isSender=" + this.zPJpxWz + ", senderId=" + this.qLLw0g + ", description=" + this.q1ORKN + ", showPayCta=" + this.uTIfLNK0 + ", title=" + this.uYRSwDm + ", customType=" + this.yxejkub + ", isSelected=" + this.mTWLV + ", uniqueId=" + this.rJCQt16 + ", bck=" + this.jAM6dcNA + ", bcv=" + this.rtsRj + ", ptt=" + this.oyaOvpOs + ", rawStatus=" + this.n84TFkA9 + ", date=" + this.bsO5Vo + ", channelUrl=" + this.sMxPLer + ", campaignId=" + this.c1pvtY + ", readEngageEvent=" + this.eImdmIyv + ", amountSize=" + this.mK94T + ", displayAmount=" + this.eTQUrp + ", status=" + this.nyeBEo + ", messageState=" + this.wtGiK9b + ", splitProgress=" + this.jdF33N + ", isLocallyMarkedAsPaid=" + this.gA0EO + ", paidStatus=" + this.fk0tr + ", memberAmount=" + this.z3luKc + ", showShareSplit=" + this.egsKh + ", isReplyAllowed=" + this.ceTXybVl + ")";
        }

        public final ChatMessageState uTIfLNK0() {
            return this.wtGiK9b;
        }

        public final boolean uYRSwDm() {
            return this.egsKh;
        }

        public final String yxejkub() {
            return this.jdF33N;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy
        public RkdvoZ zDWsfFRp() {
            return this.eLbhX59K;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ U080F(String str, String str2, RkdvoZ rkdvoZ, MessagePaymentStatus messagePaymentStatus, String str3, String str4, long j10, long j11, C2.RFQ3AA8 rfq3aa8, boolean z10, String str5, String str6, boolean z11, String str7, String str8, boolean z12, String str9, String str10, String str11, Long l10, String str12, String str13, String str14, String str15, boolean z13, int i10, String str16, SplitStatus splitStatus, ChatMessageState chatMessageState, String str17, boolean z14, SplitStatus splitStatus2, double d10, boolean z15, boolean z16, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? null : rkdvoZ, (i11 & 8) != 0 ? MessagePaymentStatus.IDLE : messagePaymentStatus, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? "" : str4, j10, j11, rfq3aa8, z10, str5, str6, z11, str7, str8, (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z12, str9, str10, str11, l10, str12, str13, str14, (i11 & 8388608) != 0 ? null : str15, (i11 & 16777216) != 0 ? false : z13, i10, (i11 & 67108864) != 0 ? "" : str16, splitStatus, chatMessageState, (i11 & 536870912) != 0 ? "" : str17, (i11 & 1073741824) != 0 ? false : z14, (i11 & Integer.MIN_VALUE) != 0 ? SplitStatus.PENDING : splitStatus2, (i12 & 1) != 0 ? 0.0d : d10, (i12 & 2) != 0 ? false : z15, (i12 & 4) != 0 ? true : z16);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements W7Cnq5 {
        public final String aNB31q;
        public final C2.RFQ3AA8 aXYSYCVY;
        public final MessagePaymentStatus bsO5Vo;
        public final boolean c1pvtY;
        public final boolean ceTXybVl;
        public final boolean d3penA;
        public final String dUI84;
        public final String eImdmIyv;
        public final boolean eLbhX59K;
        public final String eTQUrp;
        public final String egsKh;
        public final String eszJ2B0a;
        public final String f4bPf;
        public final boolean fIz14cTt;
        public final String fk0tr;
        public final String gA0EO;
        public final long ivfTYNl;
        public final androidx.compose.ui.text.LNd998w jAM6dcNA;
        public final String jdF33N;
        public final boolean m7KrVcu;
        public final String mK94T;
        public final ComposeList mTWLV;
        public final boolean myMyVU;
        public final String n84TFkA9;
        public final Long nyeBEo;
        public final int oZ7qYn;
        public final String osx7Pl0E;
        public final boolean oyaOvpOs;
        public final String q1ORKN;
        public final C2.GU39Hcg qLLw0g;
        public final boolean rJCQt16;
        public final String rjljd6i;
        public final boolean rrOpSI;
        public final ComposeList rtsRj;
        public final String sMxPLer;
        public final String sVizei;
        public final boolean sgXstV;
        public final int uTIfLNK0;
        public final boolean uYRSwDm;
        public final String wtGiK9b;
        public final long ydGaB1bU;
        public final androidx.compose.ui.text.LNd998w yxejkub;
        public final C2.W7Cnq5 z3luKc;
        public final String zDWsfFRp;
        public final ChatMessageState zPJpxWz;

        public Bv3FS(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, String displayAmount, String description, int i10, String time, ChatMessageState messageState, C2.GU39Hcg gU39Hcg, String amount, int i11, boolean z11, androidx.compose.ui.text.LNd998w annotatedStatus, ComposeList inlineStatusContentList, boolean z12, androidx.compose.ui.text.LNd998w lNd998w, ComposeList composeList, boolean z13, String senderReceiverNote, MessagePaymentStatus messagePaymentStatus, String customType, boolean z14, String uniqueId, String str, String str2, Long l10, String str3, String date, String senderPreviewText, String receiverPreviewText, C2.W7Cnq5 w7Cnq5, String str4, boolean z15, boolean z16, String payAgainCTAText, boolean z17, boolean z18, long j11, String str5, boolean z19, String str6, boolean z20, boolean z21) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(annotatedStatus, "annotatedStatus");
            Intrinsics.checkNotNullParameter(inlineStatusContentList, "inlineStatusContentList");
            Intrinsics.checkNotNullParameter(senderReceiverNote, "senderReceiverNote");
            Intrinsics.checkNotNullParameter(messagePaymentStatus, "messagePaymentStatus");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
            Intrinsics.checkNotNullParameter(receiverPreviewText, "receiverPreviewText");
            Intrinsics.checkNotNullParameter(payAgainCTAText, "payAgainCTAText");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = displayAmount;
            this.dUI84 = description;
            this.oZ7qYn = i10;
            this.rjljd6i = time;
            this.zPJpxWz = messageState;
            this.qLLw0g = gU39Hcg;
            this.q1ORKN = amount;
            this.uTIfLNK0 = i11;
            this.uYRSwDm = z11;
            this.yxejkub = annotatedStatus;
            this.mTWLV = inlineStatusContentList;
            this.rJCQt16 = z12;
            this.jAM6dcNA = lNd998w;
            this.rtsRj = composeList;
            this.oyaOvpOs = z13;
            this.n84TFkA9 = senderReceiverNote;
            this.bsO5Vo = messagePaymentStatus;
            this.sMxPLer = customType;
            this.c1pvtY = z14;
            this.eImdmIyv = uniqueId;
            this.mK94T = str;
            this.eTQUrp = str2;
            this.nyeBEo = l10;
            this.wtGiK9b = str3;
            this.jdF33N = date;
            this.gA0EO = senderPreviewText;
            this.fk0tr = receiverPreviewText;
            this.z3luKc = w7Cnq5;
            this.egsKh = str4;
            this.ceTXybVl = z15;
            this.d3penA = z16;
            this.f4bPf = payAgainCTAText;
            this.myMyVU = z17;
            this.sgXstV = z18;
            this.ydGaB1bU = j11;
            this.aNB31q = str5;
            this.fIz14cTt = z19;
            this.sVizei = str6;
            this.m7KrVcu = z20;
            this.rrOpSI = z21;
        }

        public static /* synthetic */ Bv3FS q1ORKN(Bv3FS bv3FS, String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, String str3, String str4, int i10, String str5, ChatMessageState chatMessageState, C2.GU39Hcg gU39Hcg, String str6, int i11, boolean z11, androidx.compose.ui.text.LNd998w lNd998w, ComposeList composeList, boolean z12, androidx.compose.ui.text.LNd998w lNd998w2, ComposeList composeList2, boolean z13, String str7, MessagePaymentStatus messagePaymentStatus, String str8, boolean z14, String str9, String str10, String str11, Long l10, String str12, String str13, String str14, String str15, C2.W7Cnq5 w7Cnq5, String str16, boolean z15, boolean z16, String str17, boolean z17, boolean z18, long j11, String str18, boolean z19, String str19, boolean z20, boolean z21, int i12, int i13, Object obj) {
            String str20 = (i12 & 1) != 0 ? bv3FS.eszJ2B0a : str;
            return bv3FS.qLLw0g(str20, (i12 & 2) != 0 ? bv3FS.aXYSYCVY : rfq3aa8, (i12 & 4) != 0 ? bv3FS.eLbhX59K : z10, (i12 & 8) != 0 ? bv3FS.zDWsfFRp : str2, (i12 & 16) != 0 ? bv3FS.ivfTYNl : j10, (i12 & 32) != 0 ? bv3FS.osx7Pl0E : str3, (i12 & 64) != 0 ? bv3FS.dUI84 : str4, (i12 & 128) != 0 ? bv3FS.oZ7qYn : i10, (i12 & 256) != 0 ? bv3FS.rjljd6i : str5, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? bv3FS.zPJpxWz : chatMessageState, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? bv3FS.qLLw0g : gU39Hcg, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? bv3FS.q1ORKN : str6, (i12 & 4096) != 0 ? bv3FS.uTIfLNK0 : i11, (i12 & 8192) != 0 ? bv3FS.uYRSwDm : z11, (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? bv3FS.yxejkub : lNd998w, (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? bv3FS.mTWLV : composeList, (i12 & 65536) != 0 ? bv3FS.rJCQt16 : z12, (i12 & 131072) != 0 ? bv3FS.jAM6dcNA : lNd998w2, (i12 & 262144) != 0 ? bv3FS.rtsRj : composeList2, (i12 & 524288) != 0 ? bv3FS.oyaOvpOs : z13, (i12 & 1048576) != 0 ? bv3FS.n84TFkA9 : str7, (i12 & 2097152) != 0 ? bv3FS.bsO5Vo : messagePaymentStatus, (i12 & 4194304) != 0 ? bv3FS.sMxPLer : str8, (i12 & 8388608) != 0 ? bv3FS.c1pvtY : z14, (i12 & 16777216) != 0 ? bv3FS.eImdmIyv : str9, (i12 & 33554432) != 0 ? bv3FS.mK94T : str10, (i12 & 67108864) != 0 ? bv3FS.eTQUrp : str11, (i12 & 134217728) != 0 ? bv3FS.nyeBEo : l10, (i12 & 268435456) != 0 ? bv3FS.wtGiK9b : str12, (i12 & 536870912) != 0 ? bv3FS.jdF33N : str13, (i12 & 1073741824) != 0 ? bv3FS.gA0EO : str14, (i12 & Integer.MIN_VALUE) != 0 ? bv3FS.fk0tr : str15, (i13 & 1) != 0 ? bv3FS.z3luKc : w7Cnq5, (i13 & 2) != 0 ? bv3FS.egsKh : str16, (i13 & 4) != 0 ? bv3FS.ceTXybVl : z15, (i13 & 8) != 0 ? bv3FS.d3penA : z16, (i13 & 16) != 0 ? bv3FS.f4bPf : str17, (i13 & 32) != 0 ? bv3FS.myMyVU : z17, (i13 & 64) != 0 ? bv3FS.sgXstV : z18, (i13 & 128) != 0 ? bv3FS.ydGaB1bU : j11, (i13 & 256) != 0 ? bv3FS.aNB31q : str18, (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? bv3FS.fIz14cTt : z19, (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? bv3FS.sVizei : str19, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? bv3FS.m7KrVcu : z20, (i13 & 4096) != 0 ? bv3FS.rrOpSI : z21);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.eImdmIyv;
        }

        public MessagePaymentStatus bsO5Vo() {
            return this.bsO5Vo;
        }

        public final String c1pvtY() {
            return this.f4bPf;
        }

        public boolean ceTXybVl() {
            return this.rJCQt16;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.sMxPLer;
        }

        public C2.GU39Hcg eImdmIyv() {
            return this.qLLw0g;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean eTQUrp() {
            return this.uYRSwDm;
        }

        public final boolean egsKh() {
            return this.fIz14cTt;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bv3FS)) {
                return false;
            }
            Bv3FS bv3FS = (Bv3FS) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, bv3FS.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, bv3FS.aXYSYCVY) && this.eLbhX59K == bv3FS.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, bv3FS.zDWsfFRp) && this.ivfTYNl == bv3FS.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, bv3FS.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, bv3FS.dUI84) && this.oZ7qYn == bv3FS.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, bv3FS.rjljd6i) && this.zPJpxWz == bv3FS.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, bv3FS.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, bv3FS.q1ORKN) && this.uTIfLNK0 == bv3FS.uTIfLNK0 && this.uYRSwDm == bv3FS.uYRSwDm && Intrinsics.areEqual(this.yxejkub, bv3FS.yxejkub) && Intrinsics.areEqual(this.mTWLV, bv3FS.mTWLV) && this.rJCQt16 == bv3FS.rJCQt16 && Intrinsics.areEqual(this.jAM6dcNA, bv3FS.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, bv3FS.rtsRj) && this.oyaOvpOs == bv3FS.oyaOvpOs && Intrinsics.areEqual(this.n84TFkA9, bv3FS.n84TFkA9) && this.bsO5Vo == bv3FS.bsO5Vo && Intrinsics.areEqual(this.sMxPLer, bv3FS.sMxPLer) && this.c1pvtY == bv3FS.c1pvtY && Intrinsics.areEqual(this.eImdmIyv, bv3FS.eImdmIyv) && Intrinsics.areEqual(this.mK94T, bv3FS.mK94T) && Intrinsics.areEqual(this.eTQUrp, bv3FS.eTQUrp) && Intrinsics.areEqual(this.nyeBEo, bv3FS.nyeBEo) && Intrinsics.areEqual(this.wtGiK9b, bv3FS.wtGiK9b) && Intrinsics.areEqual(this.jdF33N, bv3FS.jdF33N) && Intrinsics.areEqual(this.gA0EO, bv3FS.gA0EO) && Intrinsics.areEqual(this.fk0tr, bv3FS.fk0tr) && Intrinsics.areEqual(this.z3luKc, bv3FS.z3luKc) && Intrinsics.areEqual(this.egsKh, bv3FS.egsKh) && this.ceTXybVl == bv3FS.ceTXybVl && this.d3penA == bv3FS.d3penA && Intrinsics.areEqual(this.f4bPf, bv3FS.f4bPf) && this.myMyVU == bv3FS.myMyVU && this.sgXstV == bv3FS.sgXstV && this.ydGaB1bU == bv3FS.ydGaB1bU && Intrinsics.areEqual(this.aNB31q, bv3FS.aNB31q) && this.fIz14cTt == bv3FS.fIz14cTt && Intrinsics.areEqual(this.sVizei, bv3FS.sVizei) && this.m7KrVcu == bv3FS.m7KrVcu && this.rrOpSI == bv3FS.rrOpSI;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public String fk0tr() {
            return this.rjljd6i;
        }

        public int gA0EO() {
            return this.oZ7qYn;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + Integer.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31) + this.zPJpxWz.hashCode()) * 31;
            C2.GU39Hcg gU39Hcg = this.qLLw0g;
            int iHashCode2 = (((((((((((((iHashCode + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31) + this.q1ORKN.hashCode()) * 31) + Integer.hashCode(this.uTIfLNK0)) * 31) + Boolean.hashCode(this.uYRSwDm)) * 31) + this.yxejkub.hashCode()) * 31) + this.mTWLV.hashCode()) * 31) + Boolean.hashCode(this.rJCQt16)) * 31;
            androidx.compose.ui.text.LNd998w lNd998w = this.jAM6dcNA;
            int iHashCode3 = (iHashCode2 + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31;
            ComposeList composeList = this.rtsRj;
            int iHashCode4 = (((((((((((((iHashCode3 + (composeList == null ? 0 : composeList.hashCode())) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31) + this.n84TFkA9.hashCode()) * 31) + this.bsO5Vo.hashCode()) * 31) + this.sMxPLer.hashCode()) * 31) + Boolean.hashCode(this.c1pvtY)) * 31) + this.eImdmIyv.hashCode()) * 31;
            String str = this.mK94T;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eTQUrp;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.nyeBEo;
            int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.wtGiK9b;
            int iHashCode8 = (((((((iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.jdF33N.hashCode()) * 31) + this.gA0EO.hashCode()) * 31) + this.fk0tr.hashCode()) * 31;
            C2.W7Cnq5 w7Cnq5 = this.z3luKc;
            int iHashCode9 = (iHashCode8 + (w7Cnq5 == null ? 0 : w7Cnq5.hashCode())) * 31;
            String str4 = this.egsKh;
            int iHashCode10 = (((((((((((((iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.ceTXybVl)) * 31) + Boolean.hashCode(this.d3penA)) * 31) + this.f4bPf.hashCode()) * 31) + Boolean.hashCode(this.myMyVU)) * 31) + Boolean.hashCode(this.sgXstV)) * 31) + Long.hashCode(this.ydGaB1bU)) * 31;
            String str5 = this.aNB31q;
            int iHashCode11 = (((iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.fIz14cTt)) * 31;
            String str6 = this.sVizei;
            return ((((iHashCode11 + (str6 != null ? str6.hashCode() : 0)) * 31) + Boolean.hashCode(this.m7KrVcu)) * 31) + Boolean.hashCode(this.rrOpSI);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public String jAM6dcNA() {
            return this.dUI84;
        }

        public final boolean jdF33N() {
            return this.rrOpSI;
        }

        public String mK94T() {
            return this.n84TFkA9;
        }

        public androidx.compose.ui.text.LNd998w mTWLV() {
            return this.yxejkub;
        }

        public ComposeList n84TFkA9() {
            return this.mTWLV;
        }

        public final boolean nyeBEo() {
            return this.sgXstV;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.jdF33N;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.egsKh;
        }

        public ComposeList oyaOvpOs() {
            return this.rtsRj;
        }

        public final Bv3FS qLLw0g(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, String displayAmount, String description, int i10, String time, ChatMessageState messageState, C2.GU39Hcg gU39Hcg, String amount, int i11, boolean z11, androidx.compose.ui.text.LNd998w annotatedStatus, ComposeList inlineStatusContentList, boolean z12, androidx.compose.ui.text.LNd998w lNd998w, ComposeList composeList, boolean z13, String senderReceiverNote, MessagePaymentStatus messagePaymentStatus, String customType, boolean z14, String uniqueId, String str, String str2, Long l10, String str3, String date, String senderPreviewText, String receiverPreviewText, C2.W7Cnq5 w7Cnq5, String str4, boolean z15, boolean z16, String payAgainCTAText, boolean z17, boolean z18, long j11, String str5, boolean z19, String str6, boolean z20, boolean z21) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(annotatedStatus, "annotatedStatus");
            Intrinsics.checkNotNullParameter(inlineStatusContentList, "inlineStatusContentList");
            Intrinsics.checkNotNullParameter(senderReceiverNote, "senderReceiverNote");
            Intrinsics.checkNotNullParameter(messagePaymentStatus, "messagePaymentStatus");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
            Intrinsics.checkNotNullParameter(receiverPreviewText, "receiverPreviewText");
            Intrinsics.checkNotNullParameter(payAgainCTAText, "payAgainCTAText");
            return new Bv3FS(messageId, message, z10, senderId, j10, displayAmount, description, i10, time, messageState, gU39Hcg, amount, i11, z11, annotatedStatus, inlineStatusContentList, z12, lNd998w, composeList, z13, senderReceiverNote, messagePaymentStatus, customType, z14, uniqueId, str, str2, l10, str3, date, senderPreviewText, receiverPreviewText, w7Cnq5, str4, z15, z16, payAgainCTAText, z17, z18, j11, str5, z19, str6, z20, z21);
        }

        public C2.W7Cnq5 rJCQt16() {
            return this.z3luKc;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.ceTXybVl;
        }

        public String rtsRj() {
            return this.osx7Pl0E;
        }

        public ChatMessageState sMxPLer() {
            return this.zPJpxWz;
        }

        public String toString() {
            String str = this.eszJ2B0a;
            C2.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            boolean z10 = this.eLbhX59K;
            String str2 = this.zDWsfFRp;
            long j10 = this.ivfTYNl;
            String str3 = this.osx7Pl0E;
            String str4 = this.dUI84;
            int i10 = this.oZ7qYn;
            String str5 = this.rjljd6i;
            ChatMessageState chatMessageState = this.zPJpxWz;
            C2.GU39Hcg gU39Hcg = this.qLLw0g;
            String str6 = this.q1ORKN;
            int i11 = this.uTIfLNK0;
            boolean z11 = this.uYRSwDm;
            androidx.compose.ui.text.LNd998w lNd998w = this.yxejkub;
            ComposeList composeList = this.mTWLV;
            boolean z12 = this.rJCQt16;
            androidx.compose.ui.text.LNd998w lNd998w2 = this.jAM6dcNA;
            return "PaymentSuccessMessage(messageId=" + str + ", message=" + rfq3aa8 + ", isSender=" + z10 + ", senderId=" + str2 + ", timestamp=" + j10 + ", displayAmount=" + str3 + ", description=" + str4 + ", status=" + i10 + ", time=" + str5 + ", messageState=" + chatMessageState + ", replyModel=" + gU39Hcg + ", amount=" + str6 + ", amountSize=" + i11 + ", showAnimation=" + z11 + ", annotatedStatus=" + ((Object) lNd998w) + ", inlineStatusContentList=" + composeList + ", isReadReceiptAllowed=" + z12 + ", adminMessage=" + ((Object) lNd998w2) + ", inlineAdminContentList=" + this.rtsRj + ", isMessageUnDelivered=" + this.oyaOvpOs + ", senderReceiverNote=" + this.n84TFkA9 + ", messagePaymentStatus=" + this.bsO5Vo + ", customType=" + this.sMxPLer + ", isSelected=" + this.c1pvtY + ", uniqueId=" + this.eImdmIyv + ", bck=" + this.mK94T + ", bcv=" + this.eTQUrp + ", ptt=" + this.nyeBEo + ", rawStatus=" + this.wtGiK9b + ", date=" + this.jdF33N + ", senderPreviewText=" + this.gA0EO + ", receiverPreviewText=" + this.fk0tr + ", bean=" + this.z3luKc + ", campaignId=" + this.egsKh + ", readEngageEvent=" + this.ceTXybVl + ", isCardTappable=" + this.d3penA + ", payAgainCTAText=" + this.f4bPf + ", showPayCtaOnFirstCard=" + this.myMyVU + ", showPayCtaOnAllCards=" + this.sgXstV + ", updatedAt=" + this.ydGaB1bU + ", cardVisibleStatus=" + this.aNB31q + ", isOlderCard=" + this.fIz14cTt + ", mps=" + this.sVizei + ", isReplyAllowed=" + this.m7KrVcu + ", showSealOfTrust=" + this.rrOpSI + ")";
        }

        public androidx.compose.ui.text.LNd998w uTIfLNK0() {
            return this.jAM6dcNA;
        }

        public String uYRSwDm() {
            return this.q1ORKN;
        }

        public final boolean wtGiK9b() {
            return this.myMyVU;
        }

        public int yxejkub() {
            return this.uTIfLNK0;
        }

        public boolean z3luKc() {
            return this.d3penA;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ Bv3FS(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, String str3, String str4, int i10, String str5, ChatMessageState chatMessageState, C2.GU39Hcg gU39Hcg, String str6, int i11, boolean z11, androidx.compose.ui.text.LNd998w lNd998w, ComposeList composeList, boolean z12, androidx.compose.ui.text.LNd998w lNd998w2, ComposeList composeList2, boolean z13, String str7, MessagePaymentStatus messagePaymentStatus, String str8, boolean z14, String str9, String str10, String str11, Long l10, String str12, String str13, String str14, String str15, C2.W7Cnq5 w7Cnq5, String str16, boolean z15, boolean z16, String str17, boolean z17, boolean z18, long j11, String str18, boolean z19, String str19, boolean z20, boolean z21, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, rfq3aa8, z10, str2, j10, str3, str4, i10, str5, chatMessageState, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : gU39Hcg, str6, i11, z11, lNd998w, (32768 & i12) != 0 ? ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()) : composeList, z12, (131072 & i12) != 0 ? null : lNd998w2, (262144 & i12) != 0 ? null : composeList2, (524288 & i12) != 0 ? false : z13, (1048576 & i12) != 0 ? "" : str7, (2097152 & i12) != 0 ? MessagePaymentStatus.IDLE : messagePaymentStatus, str8, (i12 & 8388608) != 0 ? false : z14, str9, str10, str11, l10, str12, str13, str14, str15, w7Cnq5, (i13 & 2) != 0 ? null : str16, (i13 & 4) != 0 ? false : z15, (i13 & 8) != 0 ? true : z16, str17, (i13 & 32) != 0 ? false : z17, (i13 & 64) != 0 ? false : z18, j11, (i13 & 256) != 0 ? null : str18, (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z19, (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str19, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? true : z20, z21);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements W7Cnq5 {
        public final String aNB31q;
        public final C2.RFQ3AA8 aXYSYCVY;
        public final MessagePaymentStatus bsO5Vo;
        public final boolean c1pvtY;
        public final boolean ceTXybVl;
        public final boolean d3penA;
        public final String dUI84;
        public final String eImdmIyv;
        public final boolean eLbhX59K;
        public final String eTQUrp;
        public final String egsKh;
        public final String eszJ2B0a;
        public final boolean f4bPf;
        public final long fIz14cTt;
        public final String fk0tr;
        public final String gA0EO;
        public final boolean gOqrBax;
        public final C2.LNd998w hOK23P5;
        public final long ivfTYNl;
        public final androidx.compose.ui.text.LNd998w jAM6dcNA;
        public final String jdF33N;
        public final boolean m7KrVcu;
        public final String mK94T;
        public final ComposeList mTWLV;
        public final boolean myMyVU;
        public final String n84TFkA9;
        public final Long nyeBEo;
        public final int oZ7qYn;
        public final String osx7Pl0E;
        public final boolean oyaOvpOs;
        public final String q1ORKN;
        public final C2.GU39Hcg qLLw0g;
        public final boolean rJCQt16;
        public final String rjljd6i;
        public final String rrOpSI;
        public final ComposeList rtsRj;
        public final String sMxPLer;
        public final String sVizei;
        public final boolean sgXstV;
        public final int uTIfLNK0;
        public final boolean uYRSwDm;
        public final String wtGiK9b;
        public final boolean ydGaB1bU;
        public final String yiLiUsMh;
        public final androidx.compose.ui.text.LNd998w yxejkub;
        public final C2.W7Cnq5 z3luKc;
        public final String zDWsfFRp;
        public final ChatMessageState zPJpxWz;

        public Lx1jI(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, String displayAmount, String description, int i10, String time, ChatMessageState messageState, C2.GU39Hcg gU39Hcg, String amount, int i11, boolean z11, androidx.compose.ui.text.LNd998w annotatedStatus, ComposeList inlineStatusContentList, boolean z12, androidx.compose.ui.text.LNd998w lNd998w, ComposeList composeList, boolean z13, String senderReceiverNote, MessagePaymentStatus messagePaymentStatus, String customType, boolean z14, String uniqueId, String str, String str2, Long l10, String str3, String date, String senderPreviewText, String receiverPreviewText, C2.W7Cnq5 w7Cnq5, String str4, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String str5, long j11, String str6, boolean z21, String str7, C2.LNd998w lNd998w2, String str8, boolean z22) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(annotatedStatus, "annotatedStatus");
            Intrinsics.checkNotNullParameter(inlineStatusContentList, "inlineStatusContentList");
            Intrinsics.checkNotNullParameter(senderReceiverNote, "senderReceiverNote");
            Intrinsics.checkNotNullParameter(messagePaymentStatus, "messagePaymentStatus");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
            Intrinsics.checkNotNullParameter(receiverPreviewText, "receiverPreviewText");
            this.eszJ2B0a = messageId;
            this.aXYSYCVY = message;
            this.eLbhX59K = z10;
            this.zDWsfFRp = senderId;
            this.ivfTYNl = j10;
            this.osx7Pl0E = displayAmount;
            this.dUI84 = description;
            this.oZ7qYn = i10;
            this.rjljd6i = time;
            this.zPJpxWz = messageState;
            this.qLLw0g = gU39Hcg;
            this.q1ORKN = amount;
            this.uTIfLNK0 = i11;
            this.uYRSwDm = z11;
            this.yxejkub = annotatedStatus;
            this.mTWLV = inlineStatusContentList;
            this.rJCQt16 = z12;
            this.jAM6dcNA = lNd998w;
            this.rtsRj = composeList;
            this.oyaOvpOs = z13;
            this.n84TFkA9 = senderReceiverNote;
            this.bsO5Vo = messagePaymentStatus;
            this.sMxPLer = customType;
            this.c1pvtY = z14;
            this.eImdmIyv = uniqueId;
            this.mK94T = str;
            this.eTQUrp = str2;
            this.nyeBEo = l10;
            this.wtGiK9b = str3;
            this.jdF33N = date;
            this.gA0EO = senderPreviewText;
            this.fk0tr = receiverPreviewText;
            this.z3luKc = w7Cnq5;
            this.egsKh = str4;
            this.ceTXybVl = z15;
            this.d3penA = z16;
            this.f4bPf = z17;
            this.myMyVU = z18;
            this.sgXstV = z19;
            this.ydGaB1bU = z20;
            this.aNB31q = str5;
            this.fIz14cTt = j11;
            this.sVizei = str6;
            this.m7KrVcu = z21;
            this.rrOpSI = str7;
            this.hOK23P5 = lNd998w2;
            this.yiLiUsMh = str8;
            this.gOqrBax = z22;
        }

        public static /* synthetic */ Lx1jI q1ORKN(Lx1jI lx1jI, String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, String str3, String str4, int i10, String str5, ChatMessageState chatMessageState, C2.GU39Hcg gU39Hcg, String str6, int i11, boolean z11, androidx.compose.ui.text.LNd998w lNd998w, ComposeList composeList, boolean z12, androidx.compose.ui.text.LNd998w lNd998w2, ComposeList composeList2, boolean z13, String str7, MessagePaymentStatus messagePaymentStatus, String str8, boolean z14, String str9, String str10, String str11, Long l10, String str12, String str13, String str14, String str15, C2.W7Cnq5 w7Cnq5, String str16, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String str17, long j11, String str18, boolean z21, String str19, C2.LNd998w lNd998w3, String str20, boolean z22, int i12, int i13, Object obj) {
            String str21 = (i12 & 1) != 0 ? lx1jI.eszJ2B0a : str;
            return lx1jI.qLLw0g(str21, (i12 & 2) != 0 ? lx1jI.aXYSYCVY : rfq3aa8, (i12 & 4) != 0 ? lx1jI.eLbhX59K : z10, (i12 & 8) != 0 ? lx1jI.zDWsfFRp : str2, (i12 & 16) != 0 ? lx1jI.ivfTYNl : j10, (i12 & 32) != 0 ? lx1jI.osx7Pl0E : str3, (i12 & 64) != 0 ? lx1jI.dUI84 : str4, (i12 & 128) != 0 ? lx1jI.oZ7qYn : i10, (i12 & 256) != 0 ? lx1jI.rjljd6i : str5, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? lx1jI.zPJpxWz : chatMessageState, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? lx1jI.qLLw0g : gU39Hcg, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? lx1jI.q1ORKN : str6, (i12 & 4096) != 0 ? lx1jI.uTIfLNK0 : i11, (i12 & 8192) != 0 ? lx1jI.uYRSwDm : z11, (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? lx1jI.yxejkub : lNd998w, (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? lx1jI.mTWLV : composeList, (i12 & 65536) != 0 ? lx1jI.rJCQt16 : z12, (i12 & 131072) != 0 ? lx1jI.jAM6dcNA : lNd998w2, (i12 & 262144) != 0 ? lx1jI.rtsRj : composeList2, (i12 & 524288) != 0 ? lx1jI.oyaOvpOs : z13, (i12 & 1048576) != 0 ? lx1jI.n84TFkA9 : str7, (i12 & 2097152) != 0 ? lx1jI.bsO5Vo : messagePaymentStatus, (i12 & 4194304) != 0 ? lx1jI.sMxPLer : str8, (i12 & 8388608) != 0 ? lx1jI.c1pvtY : z14, (i12 & 16777216) != 0 ? lx1jI.eImdmIyv : str9, (i12 & 33554432) != 0 ? lx1jI.mK94T : str10, (i12 & 67108864) != 0 ? lx1jI.eTQUrp : str11, (i12 & 134217728) != 0 ? lx1jI.nyeBEo : l10, (i12 & 268435456) != 0 ? lx1jI.wtGiK9b : str12, (i12 & 536870912) != 0 ? lx1jI.jdF33N : str13, (i12 & 1073741824) != 0 ? lx1jI.gA0EO : str14, (i12 & Integer.MIN_VALUE) != 0 ? lx1jI.fk0tr : str15, (i13 & 1) != 0 ? lx1jI.z3luKc : w7Cnq5, (i13 & 2) != 0 ? lx1jI.egsKh : str16, (i13 & 4) != 0 ? lx1jI.ceTXybVl : z15, (i13 & 8) != 0 ? lx1jI.d3penA : z16, (i13 & 16) != 0 ? lx1jI.f4bPf : z17, (i13 & 32) != 0 ? lx1jI.myMyVU : z18, (i13 & 64) != 0 ? lx1jI.sgXstV : z19, (i13 & 128) != 0 ? lx1jI.ydGaB1bU : z20, (i13 & 256) != 0 ? lx1jI.aNB31q : str17, (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? lx1jI.fIz14cTt : j11, (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? lx1jI.sVizei : str18, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? lx1jI.m7KrVcu : z21, (i13 & 4096) != 0 ? lx1jI.rrOpSI : str19, (i13 & 8192) != 0 ? lx1jI.hOK23P5 : lNd998w3, (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? lx1jI.yiLiUsMh : str20, (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? lx1jI.gOqrBax : z22);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String aXYSYCVY() {
            return this.eImdmIyv;
        }

        public ChatMessageState bsO5Vo() {
            return this.zPJpxWz;
        }

        public final String c1pvtY() {
            return this.aNB31q;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String dUI84() {
            return this.sMxPLer;
        }

        public String eImdmIyv() {
            return this.n84TFkA9;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public final boolean eTQUrp() {
            return this.f4bPf;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Lx1jI)) {
                return false;
            }
            Lx1jI lx1jI = (Lx1jI) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY) && this.eLbhX59K == lx1jI.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, lx1jI.zDWsfFRp) && this.ivfTYNl == lx1jI.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, lx1jI.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, lx1jI.dUI84) && this.oZ7qYn == lx1jI.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, lx1jI.rjljd6i) && this.zPJpxWz == lx1jI.zPJpxWz && Intrinsics.areEqual(this.qLLw0g, lx1jI.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, lx1jI.q1ORKN) && this.uTIfLNK0 == lx1jI.uTIfLNK0 && this.uYRSwDm == lx1jI.uYRSwDm && Intrinsics.areEqual(this.yxejkub, lx1jI.yxejkub) && Intrinsics.areEqual(this.mTWLV, lx1jI.mTWLV) && this.rJCQt16 == lx1jI.rJCQt16 && Intrinsics.areEqual(this.jAM6dcNA, lx1jI.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, lx1jI.rtsRj) && this.oyaOvpOs == lx1jI.oyaOvpOs && Intrinsics.areEqual(this.n84TFkA9, lx1jI.n84TFkA9) && this.bsO5Vo == lx1jI.bsO5Vo && Intrinsics.areEqual(this.sMxPLer, lx1jI.sMxPLer) && this.c1pvtY == lx1jI.c1pvtY && Intrinsics.areEqual(this.eImdmIyv, lx1jI.eImdmIyv) && Intrinsics.areEqual(this.mK94T, lx1jI.mK94T) && Intrinsics.areEqual(this.eTQUrp, lx1jI.eTQUrp) && Intrinsics.areEqual(this.nyeBEo, lx1jI.nyeBEo) && Intrinsics.areEqual(this.wtGiK9b, lx1jI.wtGiK9b) && Intrinsics.areEqual(this.jdF33N, lx1jI.jdF33N) && Intrinsics.areEqual(this.gA0EO, lx1jI.gA0EO) && Intrinsics.areEqual(this.fk0tr, lx1jI.fk0tr) && Intrinsics.areEqual(this.z3luKc, lx1jI.z3luKc) && Intrinsics.areEqual(this.egsKh, lx1jI.egsKh) && this.ceTXybVl == lx1jI.ceTXybVl && this.d3penA == lx1jI.d3penA && this.f4bPf == lx1jI.f4bPf && this.myMyVU == lx1jI.myMyVU && this.sgXstV == lx1jI.sgXstV && this.ydGaB1bU == lx1jI.ydGaB1bU && Intrinsics.areEqual(this.aNB31q, lx1jI.aNB31q) && this.fIz14cTt == lx1jI.fIz14cTt && Intrinsics.areEqual(this.sVizei, lx1jI.sVizei) && this.m7KrVcu == lx1jI.m7KrVcu && Intrinsics.areEqual(this.rrOpSI, lx1jI.rrOpSI) && Intrinsics.areEqual(this.hOK23P5, lx1jI.hOK23P5) && Intrinsics.areEqual(this.yiLiUsMh, lx1jI.yiLiUsMh) && this.gOqrBax == lx1jI.gOqrBax;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public boolean fk0tr() {
            return this.rJCQt16;
        }

        public final boolean gA0EO() {
            return this.m7KrVcu;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + Integer.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode()) * 31) + this.zPJpxWz.hashCode()) * 31;
            C2.GU39Hcg gU39Hcg = this.qLLw0g;
            int iHashCode2 = (((((((((((((iHashCode + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31) + this.q1ORKN.hashCode()) * 31) + Integer.hashCode(this.uTIfLNK0)) * 31) + Boolean.hashCode(this.uYRSwDm)) * 31) + this.yxejkub.hashCode()) * 31) + this.mTWLV.hashCode()) * 31) + Boolean.hashCode(this.rJCQt16)) * 31;
            androidx.compose.ui.text.LNd998w lNd998w = this.jAM6dcNA;
            int iHashCode3 = (iHashCode2 + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31;
            ComposeList composeList = this.rtsRj;
            int iHashCode4 = (((((((((((((iHashCode3 + (composeList == null ? 0 : composeList.hashCode())) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31) + this.n84TFkA9.hashCode()) * 31) + this.bsO5Vo.hashCode()) * 31) + this.sMxPLer.hashCode()) * 31) + Boolean.hashCode(this.c1pvtY)) * 31) + this.eImdmIyv.hashCode()) * 31;
            String str = this.mK94T;
            int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eTQUrp;
            int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Long l10 = this.nyeBEo;
            int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str3 = this.wtGiK9b;
            int iHashCode8 = (((((((iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.jdF33N.hashCode()) * 31) + this.gA0EO.hashCode()) * 31) + this.fk0tr.hashCode()) * 31;
            C2.W7Cnq5 w7Cnq5 = this.z3luKc;
            int iHashCode9 = (iHashCode8 + (w7Cnq5 == null ? 0 : w7Cnq5.hashCode())) * 31;
            String str4 = this.egsKh;
            int iHashCode10 = (((((((((((((iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.ceTXybVl)) * 31) + Boolean.hashCode(this.d3penA)) * 31) + Boolean.hashCode(this.f4bPf)) * 31) + Boolean.hashCode(this.myMyVU)) * 31) + Boolean.hashCode(this.sgXstV)) * 31) + Boolean.hashCode(this.ydGaB1bU)) * 31;
            String str5 = this.aNB31q;
            int iHashCode11 = (((iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31) + Long.hashCode(this.fIz14cTt)) * 31;
            String str6 = this.sVizei;
            int iHashCode12 = (((iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.m7KrVcu)) * 31;
            String str7 = this.rrOpSI;
            int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
            C2.LNd998w lNd998w2 = this.hOK23P5;
            int iHashCode14 = (iHashCode13 + (lNd998w2 == null ? 0 : lNd998w2.hashCode())) * 31;
            String str8 = this.yiLiUsMh;
            return ((iHashCode14 + (str8 != null ? str8.hashCode() : 0)) * 31) + Boolean.hashCode(this.gOqrBax);
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String ivfTYNl() {
            return this.zDWsfFRp;
        }

        public String jAM6dcNA() {
            return this.osx7Pl0E;
        }

        public boolean jdF33N() {
            return this.d3penA;
        }

        public final boolean mK94T() {
            return this.myMyVU;
        }

        public final String mTWLV() {
            return this.yiLiUsMh;
        }

        public MessagePaymentStatus n84TFkA9() {
            return this.bsO5Vo;
        }

        public int nyeBEo() {
            return this.oZ7qYn;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String oZ7qYn() {
            return this.jdF33N;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String osx7Pl0E() {
            return this.egsKh;
        }

        public ComposeList oyaOvpOs() {
            return this.mTWLV;
        }

        public final Lx1jI qLLw0g(String messageId, C2.RFQ3AA8 message, boolean z10, String senderId, long j10, String displayAmount, String description, int i10, String time, ChatMessageState messageState, C2.GU39Hcg gU39Hcg, String amount, int i11, boolean z11, androidx.compose.ui.text.LNd998w annotatedStatus, ComposeList inlineStatusContentList, boolean z12, androidx.compose.ui.text.LNd998w lNd998w, ComposeList composeList, boolean z13, String senderReceiverNote, MessagePaymentStatus messagePaymentStatus, String customType, boolean z14, String uniqueId, String str, String str2, Long l10, String str3, String date, String senderPreviewText, String receiverPreviewText, C2.W7Cnq5 w7Cnq5, String str4, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String str5, long j11, String str6, boolean z21, String str7, C2.LNd998w lNd998w2, String str8, boolean z22) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(messageState, "messageState");
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(annotatedStatus, "annotatedStatus");
            Intrinsics.checkNotNullParameter(inlineStatusContentList, "inlineStatusContentList");
            Intrinsics.checkNotNullParameter(senderReceiverNote, "senderReceiverNote");
            Intrinsics.checkNotNullParameter(messagePaymentStatus, "messagePaymentStatus");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(senderPreviewText, "senderPreviewText");
            Intrinsics.checkNotNullParameter(receiverPreviewText, "receiverPreviewText");
            return new Lx1jI(messageId, message, z10, senderId, j10, displayAmount, description, i10, time, messageState, gU39Hcg, amount, i11, z11, annotatedStatus, inlineStatusContentList, z12, lNd998w, composeList, z13, senderReceiverNote, messagePaymentStatus, customType, z14, uniqueId, str, str2, l10, str3, date, senderPreviewText, receiverPreviewText, w7Cnq5, str4, z15, z16, z17, z18, z19, z20, str5, j11, str6, z21, str7, lNd998w2, str8, z22);
        }

        public String rJCQt16() {
            return this.dUI84;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public boolean rjljd6i() {
            return this.ceTXybVl;
        }

        public final C2.LNd998w rtsRj() {
            return this.hOK23P5;
        }

        public C2.GU39Hcg sMxPLer() {
            return this.qLLw0g;
        }

        public String toString() {
            String str = this.eszJ2B0a;
            C2.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            boolean z10 = this.eLbhX59K;
            String str2 = this.zDWsfFRp;
            long j10 = this.ivfTYNl;
            String str3 = this.osx7Pl0E;
            String str4 = this.dUI84;
            int i10 = this.oZ7qYn;
            String str5 = this.rjljd6i;
            ChatMessageState chatMessageState = this.zPJpxWz;
            C2.GU39Hcg gU39Hcg = this.qLLw0g;
            String str6 = this.q1ORKN;
            int i11 = this.uTIfLNK0;
            boolean z11 = this.uYRSwDm;
            androidx.compose.ui.text.LNd998w lNd998w = this.yxejkub;
            ComposeList composeList = this.mTWLV;
            boolean z12 = this.rJCQt16;
            androidx.compose.ui.text.LNd998w lNd998w2 = this.jAM6dcNA;
            return "PaymentFailureMessage(messageId=" + str + ", message=" + rfq3aa8 + ", isSender=" + z10 + ", senderId=" + str2 + ", timestamp=" + j10 + ", displayAmount=" + str3 + ", description=" + str4 + ", status=" + i10 + ", time=" + str5 + ", messageState=" + chatMessageState + ", replyModel=" + gU39Hcg + ", amount=" + str6 + ", amountSize=" + i11 + ", showAnimation=" + z11 + ", annotatedStatus=" + ((Object) lNd998w) + ", inlineStatusContentList=" + composeList + ", isReadReceiptAllowed=" + z12 + ", adminMessage=" + ((Object) lNd998w2) + ", inlineAdminContentList=" + this.rtsRj + ", isMessageUnDelivered=" + this.oyaOvpOs + ", senderReceiverNote=" + this.n84TFkA9 + ", messagePaymentStatus=" + this.bsO5Vo + ", customType=" + this.sMxPLer + ", isSelected=" + this.c1pvtY + ", uniqueId=" + this.eImdmIyv + ", bck=" + this.mK94T + ", bcv=" + this.eTQUrp + ", ptt=" + this.nyeBEo + ", rawStatus=" + this.wtGiK9b + ", date=" + this.jdF33N + ", senderPreviewText=" + this.gA0EO + ", receiverPreviewText=" + this.fk0tr + ", bean=" + this.z3luKc + ", campaignId=" + this.egsKh + ", readEngageEvent=" + this.ceTXybVl + ", isCardTappable=" + this.d3penA + ", showCtaOnFirstCard=" + this.f4bPf + ", showCtaOnAllCards=" + this.myMyVU + ", showInlineCTAOnLastCard=" + this.sgXstV + ", showInlineCTAOnAllCard=" + this.ydGaB1bU + ", retryCTAText=" + this.aNB31q + ", updatedAt=" + this.fIz14cTt + ", cardVisibleStatus=" + this.sVizei + ", isOlderCard=" + this.m7KrVcu + ", mps=" + this.rrOpSI + ", inlineCTAErrorData=" + this.hOK23P5 + ", ctaDeepLink=" + this.yiLiUsMh + ", isReplyAllowed=" + this.gOqrBax + ")";
        }

        public int uTIfLNK0() {
            return this.uTIfLNK0;
        }

        public androidx.compose.ui.text.LNd998w uYRSwDm() {
            return this.yxejkub;
        }

        public String wtGiK9b() {
            return this.rjljd6i;
        }

        public C2.W7Cnq5 yxejkub() {
            return this.z3luKc;
        }

        @Override // com.paytm.android.chat.data.models.messages.W7Cnq5
        public String zPJpxWz() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ Lx1jI(String str, C2.RFQ3AA8 rfq3aa8, boolean z10, String str2, long j10, String str3, String str4, int i10, String str5, ChatMessageState chatMessageState, C2.GU39Hcg gU39Hcg, String str6, int i11, boolean z11, androidx.compose.ui.text.LNd998w lNd998w, ComposeList composeList, boolean z12, androidx.compose.ui.text.LNd998w lNd998w2, ComposeList composeList2, boolean z13, String str7, MessagePaymentStatus messagePaymentStatus, String str8, boolean z14, String str9, String str10, String str11, Long l10, String str12, String str13, String str14, String str15, C2.W7Cnq5 w7Cnq5, String str16, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String str17, long j11, String str18, boolean z21, String str19, C2.LNd998w lNd998w3, String str20, boolean z22, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, rfq3aa8, z10, str2, j10, str3, str4, i10, str5, chatMessageState, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : gU39Hcg, str6, i11, z11, lNd998w, (i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()) : composeList, (65536 & i12) != 0 ? false : z12, (131072 & i12) != 0 ? null : lNd998w2, (262144 & i12) != 0 ? null : composeList2, (524288 & i12) != 0 ? false : z13, (1048576 & i12) != 0 ? "" : str7, (2097152 & i12) != 0 ? MessagePaymentStatus.IDLE : messagePaymentStatus, str8, (i12 & 8388608) != 0 ? false : z14, str9, str10, str11, l10, str12, str13, str14, str15, w7Cnq5, (i13 & 2) != 0 ? null : str16, (i13 & 4) != 0 ? false : z15, (i13 & 8) != 0 ? true : z16, (i13 & 16) != 0 ? false : z17, (i13 & 32) != 0 ? false : z18, (i13 & 64) != 0 ? false : z19, (i13 & 128) != 0 ? false : z20, (i13 & 256) != 0 ? null : str17, j11, (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str18, (i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z21, (i13 & 4096) != 0 ? null : str19, (i13 & 8192) != 0 ? null : lNd998w3, (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str20, (i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? true : z22);
        }
    }
}
