package T2;

import D7.GU39Hcg;
import D7.RFQ3AA8;
import X7.bmQ.LXsi;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static RFQ3AA8 aXYSYCVY;
    public static RFQ3AA8 bsO5Vo;
    public static RFQ3AA8 c1pvtY;
    public static RFQ3AA8 ceTXybVl;
    public static RFQ3AA8 dUI84;
    public static RFQ3AA8 eImdmIyv;
    public static RFQ3AA8 eLbhX59K;
    public static RFQ3AA8 eTQUrp;
    public static RFQ3AA8 egsKh;
    public static RFQ3AA8 fk0tr;
    public static RFQ3AA8 gA0EO;
    public static RFQ3AA8 ivfTYNl;
    public static RFQ3AA8 jAM6dcNA;
    public static RFQ3AA8 jdF33N;
    public static RFQ3AA8 mK94T;
    public static RFQ3AA8 mTWLV;
    public static RFQ3AA8 n84TFkA9;
    public static RFQ3AA8 nyeBEo;
    public static RFQ3AA8 oZ7qYn;
    public static RFQ3AA8 osx7Pl0E;
    public static RFQ3AA8 oyaOvpOs;
    public static RFQ3AA8 q1ORKN;
    public static RFQ3AA8 qLLw0g;
    public static RFQ3AA8 rJCQt16;
    public static RFQ3AA8 rjljd6i;
    public static RFQ3AA8 rtsRj;
    public static RFQ3AA8 sMxPLer;
    public static RFQ3AA8 uTIfLNK0;
    public static RFQ3AA8 uYRSwDm;
    public static RFQ3AA8 wtGiK9b;
    public static RFQ3AA8 yxejkub;
    public static RFQ3AA8 z3luKc;
    public static RFQ3AA8 zDWsfFRp;
    public static RFQ3AA8 zPJpxWz;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final int d3penA = 8;

    /* JADX INFO: renamed from: T2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C0187MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatUserType.values().length];
            try {
                iArr[ChatUserType.MOBILE_NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatUserType.BANK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatUserType.VPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatUserType.CUSTOMER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChatUserType.MERCHANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final void aNB31q(int i10) {
        RFQ3AA8 rfq3aa8 = mK94T;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("resultCount", String.valueOf(i10));
        }
        RFQ3AA8 rfq3aa9 = mK94T;
        if (rfq3aa9 != null) {
            zDWsfFRp(rfq3aa9);
        }
        mK94T = null;
    }

    public final void aXYSYCVY(String state, ChatUserType chatUserType) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = chatUserType == null ? -1 : C0187MY3jR.eszJ2B0a[chatUserType.ordinal()];
        if (i10 == 1) {
            wZvYQ();
        } else if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
            kOOHmYh(state);
        }
    }

    public final void ajI4U() {
        RFQ3AA8 rfq3aa8 = z3luKc;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        z3luKc = null;
    }

    public final void akPTh9t(String str) {
        RFQ3AA8 rfq3aa8 = qLLw0g;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("state", str);
        }
        RFQ3AA8 rfq3aa9 = qLLw0g;
        if (rfq3aa9 != null) {
            zDWsfFRp(rfq3aa9);
        }
        qLLw0g = null;
    }

    public final void baBvqf() {
        RFQ3AA8 rfq3aa8 = dUI84;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        dUI84 = null;
    }

    public final void bsO5Vo() {
        RFQ3AA8 rfq3aa8 = wtGiK9b;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("PayVisibilitySource", "Pay"));
        wtGiK9b = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("PayVisibilitySource_Pay");
        }
    }

    public final void bzHsCEa() {
        RFQ3AA8 rfq3aa8 = rjljd6i;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        rjljd6i = null;
    }

    public final void c1pvtY() {
        RFQ3AA8 rfq3aa8 = dUI84;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        dUI84 = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatSingleChat", "PostMtTransaction"));
        dUI84 = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatSingleChat_PostMtTransaction");
        }
    }

    public final void ceTXybVl() {
        RFQ3AA8 rfq3aa8 = jAM6dcNA;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        jAM6dcNA = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatHomeRender", "TabsPagingDataCreation"));
        jAM6dcNA = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatHomeRender_TabsPagingDataCreation");
        }
    }

    public final void cn2fu(boolean z10) {
        RFQ3AA8 rfq3aa8 = egsKh;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("isSuccess", String.valueOf(z10));
        }
        RFQ3AA8 rfq3aa9 = egsKh;
        if (rfq3aa9 != null) {
            zDWsfFRp(rfq3aa9);
        }
        egsKh = null;
    }

    public final void d3penA() {
        RFQ3AA8 rfq3aa8 = oyaOvpOs;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        oyaOvpOs = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatHomeRender_DBPopulator", "WriteChannelsInDB"));
        oyaOvpOs = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatHomeRender_DBPopulator_WriteChannelsInDB");
        }
    }

    public final void dUI84() {
        RFQ3AA8 rfq3aa8 = rJCQt16;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        rJCQt16 = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatHomeRender", "ChannelsPagingDataCreation"));
        rJCQt16 = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatHomeRender_ChannelsPagingDataCreation");
        }
    }

    public final void dhljW() {
        RFQ3AA8 rfq3aa8 = wtGiK9b;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        wtGiK9b = null;
    }

    public final void e13FQ6() {
        RFQ3AA8 rfq3aa8 = jdF33N;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        jdF33N = null;
    }

    public final void eImdmIyv() {
        RFQ3AA8 rfq3aa8 = osx7Pl0E;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        osx7Pl0E = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatProfile", "ProfileDataRendered"));
        osx7Pl0E = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatProfile_ProfileDataRendered");
        }
    }

    public final void eLbhX59K(String state, ChatUserType chatUserType) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = chatUserType == null ? -1 : C0187MY3jR.eszJ2B0a[chatUserType.ordinal()];
        if (i10 == 1) {
            akPTh9t(state);
        } else if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
            htsFy(state);
        }
    }

    public final void egsKh() {
        RFQ3AA8 rfq3aa8 = aXYSYCVY;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        aXYSYCVY = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatChannelListing", "SwipedToChat"));
        aXYSYCVY = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatChannelListing_SwipedToChat");
        }
    }

    public final void eszJ2B0a(boolean z10) {
        RFQ3AA8 rfq3aa8 = zPJpxWz;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("refIdPassedFromMT", String.valueOf(z10));
        }
    }

    public final void f4bPf() {
        RFQ3AA8 rfq3aa8 = mTWLV;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        mTWLV = null;
    }

    public final void fIz14cTt() {
        RFQ3AA8 rfq3aa8 = bsO5Vo;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        bsO5Vo = null;
    }

    public final void fk0tr() {
        RFQ3AA8 rfq3aa8 = z3luKc;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("PayVisibilitySource", "SelfTransfer"));
        z3luKc = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("PayVisibilitySource_SelfTransfer");
        }
    }

    public final void gA0EO() {
        RFQ3AA8 rfq3aa8 = jdF33N;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("PayVisibilitySource", "Scan"));
        jdF33N = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("PayVisibilitySource_Scan");
        }
    }

    public final void gOqrBax() {
        RFQ3AA8 rfq3aa8 = oZ7qYn;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        oZ7qYn = null;
    }

    public final void gbFHS2() {
        RFQ3AA8 rfq3aa8 = c1pvtY;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        c1pvtY = null;
    }

    public final void hOK23P5() {
        RFQ3AA8 rfq3aa8 = zDWsfFRp;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        zDWsfFRp = null;
    }

    public final void htsFy(String str) {
        RFQ3AA8 rfq3aa8 = uYRSwDm;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("state", str);
        }
        RFQ3AA8 rfq3aa9 = uYRSwDm;
        if (rfq3aa9 != null) {
            zDWsfFRp(rfq3aa9);
        }
        uYRSwDm = null;
    }

    public final void iQPti() {
        RFQ3AA8 rfq3aa8 = aXYSYCVY;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        aXYSYCVY = null;
    }

    public final boolean ivfTYNl() {
        return !StringsKt.isBlank(N2.MY3jR.eszJ2B0a().mK94T().getString("LAST_CHANNEL_CHANGE_LOG_TOKEN", ""));
    }

    public final void jAM6dcNA() {
        RFQ3AA8 rfq3aa8 = rjljd6i;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        rjljd6i = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatSingleChat", "OnVisibilityOfMessagesNotification"));
        rjljd6i = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatSingleChat_OnVisibilityOfMessagesNotification");
        }
    }

    public final void jNLC3lHE() {
        RFQ3AA8 rfq3aa8 = eLbhX59K;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        eLbhX59K = null;
    }

    public final void jdF33N(String resolveMethod) {
        Intrinsics.checkNotNullParameter(resolveMethod, "resolveMethod");
        RFQ3AA8 rfq3aa8 = ceTXybVl;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        ceTXybVl = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ResolveChannel", "ResolveDeeplinkRemoteChannel"));
        ceTXybVl = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ResolveChannel_ResolveDeeplinkRemoteChannel");
        }
        RFQ3AA8 rfq3aa9 = ceTXybVl;
        if (rfq3aa9 != null) {
            rfq3aa9.aXYSYCVY("resolveMethod", resolveMethod);
        }
    }

    public final void kOOHmYh(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        RFQ3AA8 rfq3aa8 = yxejkub;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("state", state);
        }
        RFQ3AA8 rfq3aa9 = yxejkub;
        if (rfq3aa9 != null) {
            zDWsfFRp(rfq3aa9);
        }
        yxejkub = null;
    }

    public final void m7KrVcu() {
        RFQ3AA8 rfq3aa8 = nyeBEo;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        nyeBEo = null;
    }

    public final void mK94T() {
        RFQ3AA8 rfq3aa8 = sMxPLer;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        sMxPLer = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("MessageListRender", "ChannelMetaRender"));
        sMxPLer = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("MessageListRender_ChannelMetaRender");
        }
    }

    public final void mTWLV() {
        RFQ3AA8 rfq3aa8 = ivfTYNl;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        ivfTYNl = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("MessageListRender", "messagesFetching"));
        ivfTYNl = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("MessageListRender_messagesFetching");
        }
    }

    public final void myMyVU() {
        RFQ3AA8 rfq3aa8 = rJCQt16;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        rJCQt16 = null;
    }

    public final void n84TFkA9(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        RFQ3AA8 rfq3aa8 = uYRSwDm;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        uYRSwDm = null;
        RFQ3AA8 rfq3aa9 = yxejkub;
        if (rfq3aa9 != null) {
            rfq3aa9.osx7Pl0E();
        }
        yxejkub = null;
        RFQ3AA8.MY3jR mY3jR = RFQ3AA8.rjljd6i;
        RFQ3AA8 rfq3aa8AXYSYCVY = mY3jR.aXYSYCVY(new GU39Hcg("MT_Chat", "PayVisibility_" + type));
        uYRSwDm = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("MT_Chat_PayVisibility_" + type);
        }
        RFQ3AA8 rfq3aa8AXYSYCVY2 = mY3jR.aXYSYCVY(new GU39Hcg("MT_Chat", "MessagesVisibility_" + type));
        yxejkub = rfq3aa8AXYSYCVY2;
        if (rfq3aa8AXYSYCVY2 != null) {
            rfq3aa8AXYSYCVY2.uTIfLNK0("MT_Chat_MessagesVisibility_" + type);
        }
    }

    public final void nyeBEo() {
        RFQ3AA8 rfq3aa8 = rtsRj;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        rtsRj = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatHomeRender", "RenderPagingDataOnView"));
        rtsRj = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatHomeRender_RenderPagingDataOnView");
        }
    }

    public final void oFBLnx7() {
        RFQ3AA8 rfq3aa8 = sMxPLer;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        sMxPLer = null;
    }

    public final void oZ7qYn(CJRCommonNetworkCall.VerticalId verticalId, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        RFQ3AA8 rfq3aa8 = eTQUrp;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        eTQUrp = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatContentProviderPagination", "BuildPagination"));
        rfq3aa8AXYSYCVY.aXYSYCVY("limit", String.valueOf(i10));
        rfq3aa8AXYSYCVY.aXYSYCVY("hasChangelogToken", String.valueOf(eszJ2B0a.ivfTYNl()));
        rfq3aa8AXYSYCVY.aXYSYCVY("searchQueryLength", String.valueOf(i11));
        rfq3aa8AXYSYCVY.aXYSYCVY("customTypeFilterCount", String.valueOf(i12));
        eTQUrp = rfq3aa8AXYSYCVY;
        rfq3aa8AXYSYCVY.uTIfLNK0("ChatContentProviderPagination_" + verticalId.name() + "_BuildPagination");
    }

    public final void oqgjooY() {
        RFQ3AA8 rfq3aa8 = uTIfLNK0;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        uTIfLNK0 = null;
    }

    public final void osx7Pl0E() {
        RFQ3AA8 rfq3aa8 = mTWLV;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        mTWLV = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatHomeRender", "ViewCreation"));
        mTWLV = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatHomeRender_ViewCreation");
        }
    }

    public final void oyaOvpOs() {
        RFQ3AA8 rfq3aa8 = qLLw0g;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        qLLw0g = null;
        RFQ3AA8 rfq3aa9 = q1ORKN;
        if (rfq3aa9 != null) {
            rfq3aa9.osx7Pl0E();
        }
        q1ORKN = null;
        RFQ3AA8 rfq3aa10 = uTIfLNK0;
        if (rfq3aa10 != null) {
            rfq3aa10.osx7Pl0E();
        }
        uTIfLNK0 = null;
        RFQ3AA8.MY3jR mY3jR = RFQ3AA8.rjljd6i;
        RFQ3AA8 rfq3aa8AXYSYCVY = mY3jR.aXYSYCVY(new GU39Hcg("MT_Chat", "PayVisibility_MobileNumber"));
        qLLw0g = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("MT_Chat_PayVisibility_MobileNumber");
        }
        RFQ3AA8 rfq3aa8AXYSYCVY2 = mY3jR.aXYSYCVY(new GU39Hcg("MT_Chat", "MessagesVisibility_MobileNumber"));
        q1ORKN = rfq3aa8AXYSYCVY2;
        if (rfq3aa8AXYSYCVY2 != null) {
            rfq3aa8AXYSYCVY2.uTIfLNK0("MT_Chat_MessagesVisibility_MobileNumber");
        }
        RFQ3AA8 rfq3aa8AXYSYCVY3 = mY3jR.aXYSYCVY(new GU39Hcg("MT_Chat", "ShellUI_MobileNumber"));
        uTIfLNK0 = rfq3aa8AXYSYCVY3;
        if (rfq3aa8AXYSYCVY3 != null) {
            rfq3aa8AXYSYCVY3.uTIfLNK0("MT_Chat_ShellUI_MobileNumber");
        }
    }

    public final void pGHyP(int i10) {
        RFQ3AA8 rfq3aa8 = oyaOvpOs;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("channelCount", String.valueOf(i10));
        }
        RFQ3AA8 rfq3aa9 = oyaOvpOs;
        if (rfq3aa9 != null) {
            zDWsfFRp(rfq3aa9);
        }
        oyaOvpOs = null;
    }

    public final void pXVfQS() {
        RFQ3AA8 rfq3aa8 = zPJpxWz;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        zPJpxWz = null;
    }

    public final void q1ORKN() {
        RFQ3AA8 rfq3aa8 = gA0EO;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("PayVisibilitySource", "EBD"));
        gA0EO = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("PayVisibilitySource_EBD");
        }
    }

    public final void qCP0O(boolean z10) {
        RFQ3AA8 rfq3aa8 = egsKh;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("isSuccess", String.valueOf(z10));
        }
        RFQ3AA8 rfq3aa9 = ceTXybVl;
        if (rfq3aa9 != null) {
            zDWsfFRp(rfq3aa9);
        }
        ceTXybVl = null;
    }

    public final void qLLw0g() {
        RFQ3AA8 rfq3aa8 = bsO5Vo;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        bsO5Vo = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("MessageListRender", "FetchDBChannelAndroid"));
        bsO5Vo = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("MessageListRender_FetchDBChannelAndroid");
        }
    }

    public final void rCZ0V(int i10) {
        RFQ3AA8 rfq3aa8 = jAM6dcNA;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("tabsCount", String.valueOf(i10));
        }
        RFQ3AA8 rfq3aa9 = jAM6dcNA;
        if (rfq3aa9 != null) {
            zDWsfFRp(rfq3aa9);
        }
        jAM6dcNA = null;
    }

    public final void rJCQt16() {
        RFQ3AA8 rfq3aa8 = oZ7qYn;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        oZ7qYn = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatSingleChat", "OnVisibilityOfMessagesDeepLink"));
        oZ7qYn = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatSingleChat_OnVisibilityOfMessagesDeepLink");
        }
    }

    public final void rjljd6i(CJRCommonNetworkCall.VerticalId verticalId, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        RFQ3AA8 rfq3aa8 = eImdmIyv;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        eImdmIyv = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatContentProvider", "DatabaseQuery"));
        rfq3aa8AXYSYCVY.aXYSYCVY("limit", String.valueOf(i10));
        rfq3aa8AXYSYCVY.aXYSYCVY("hasChangelogToken", String.valueOf(eszJ2B0a.ivfTYNl()));
        rfq3aa8AXYSYCVY.aXYSYCVY("searchQueryLength", String.valueOf(i11));
        rfq3aa8AXYSYCVY.aXYSYCVY("customTypeFilterCount", String.valueOf(i12));
        eImdmIyv = rfq3aa8AXYSYCVY;
        rfq3aa8AXYSYCVY.uTIfLNK0("ChatContentProvider_" + verticalId.name() + "_DatabaseQuery");
    }

    public final void rrOpSI() {
        RFQ3AA8 rfq3aa8 = n84TFkA9;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        n84TFkA9 = null;
    }

    public final void rtsRj() {
        RFQ3AA8 rfq3aa8 = eLbhX59K;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        eLbhX59K = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatSingleChat", "OnVisibilityOfMessages"));
        eLbhX59K = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatSingleChat_OnVisibilityOfMessages");
        }
    }

    public final void sMxPLer() {
        RFQ3AA8 rfq3aa8 = zPJpxWz;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        zPJpxWz = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatSingleChat", "OnPayClick"));
        zPJpxWz = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ChatSingleChat_OnPayClick");
        }
    }

    public final void sVizei() {
        RFQ3AA8 rfq3aa8 = gA0EO;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        gA0EO = null;
    }

    public final void sgXstV() {
        RFQ3AA8 rfq3aa8 = eTQUrp;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        eTQUrp = null;
    }

    public final void supclA() {
        RFQ3AA8 rfq3aa8 = rtsRj;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        rtsRj = null;
    }

    public final void uTIfLNK0() {
        RFQ3AA8 rfq3aa8 = nyeBEo;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        nyeBEo = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("EventFlux", "Chat_EnrichedData"));
        nyeBEo = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("EventFlux_Chat_EnrichedData");
        }
    }

    public final void uYRSwDm() {
        RFQ3AA8 rfq3aa8 = n84TFkA9;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        n84TFkA9 = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("MessageListRender", "ViewCreation"));
        n84TFkA9 = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("MessageListRender_ViewCreation");
        }
    }

    public final void wZvYQ() {
        RFQ3AA8 rfq3aa8 = q1ORKN;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        q1ORKN = null;
    }

    public final void wtGiK9b(String resolveMethod) {
        Intrinsics.checkNotNullParameter(resolveMethod, "resolveMethod");
        RFQ3AA8 rfq3aa8 = egsKh;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        egsKh = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ResolveChannel", "ResolveDeeplinkLocalChannel"));
        egsKh = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("ResolveChannel_ResolveDeeplinkLocalChannel");
        }
        RFQ3AA8 rfq3aa9 = egsKh;
        if (rfq3aa9 != null) {
            rfq3aa9.aXYSYCVY("resolveMethod", resolveMethod);
        }
    }

    public final void yRhi0ouT() {
        RFQ3AA8 rfq3aa8 = fk0tr;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        fk0tr = null;
    }

    public final void ydGaB1bU(int i10) {
        RFQ3AA8 rfq3aa8 = eImdmIyv;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("resultCount", String.valueOf(i10));
        }
        RFQ3AA8 rfq3aa9 = eImdmIyv;
        if (rfq3aa9 != null) {
            zDWsfFRp(rfq3aa9);
        }
        eImdmIyv = null;
    }

    public final void yiLiUsMh() {
        RFQ3AA8 rfq3aa8 = ivfTYNl;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        ivfTYNl = null;
    }

    public final void yxejkub() {
        RFQ3AA8 rfq3aa8 = zDWsfFRp;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        zDWsfFRp = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("MessageListRender", "channelFetching"));
        zDWsfFRp = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("MessageListRender_channelFetching");
        }
    }

    public final void z3luKc() {
        RFQ3AA8 rfq3aa8 = fk0tr;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("PayVisibilitySource", "Split"));
        fk0tr = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("PayVisibilitySource_Split");
        }
    }

    public final void zDWsfFRp(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
        }
    }

    public final void zPJpxWz(CJRCommonNetworkCall.VerticalId verticalId, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        RFQ3AA8 rfq3aa8 = mK94T;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        mK94T = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("ChatContentProvider", "ResultTransformation"));
        rfq3aa8AXYSYCVY.aXYSYCVY("limit", String.valueOf(i10));
        rfq3aa8AXYSYCVY.aXYSYCVY("hasChangelogToken", String.valueOf(eszJ2B0a.ivfTYNl()));
        rfq3aa8AXYSYCVY.aXYSYCVY("searchQueryLength", String.valueOf(i11));
        rfq3aa8AXYSYCVY.aXYSYCVY("customTypeFilterCount", String.valueOf(i12));
        mK94T = rfq3aa8AXYSYCVY;
        rfq3aa8AXYSYCVY.uTIfLNK0("ChatContentProvider_" + verticalId.name() + "_ResultTransformation");
    }

    public final void zlPyDfl() {
        RFQ3AA8 rfq3aa8 = osx7Pl0E;
        if (rfq3aa8 != null) {
            zDWsfFRp(rfq3aa8);
        }
        osx7Pl0E = null;
    }

    public final void eTQUrp() {
        RFQ3AA8 rfq3aa8 = c1pvtY;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        c1pvtY = null;
        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg("MessageListRender", LXsi.vFQmuWrutODbAn));
        c1pvtY = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("MessageListRender_MessageRender");
        }
    }
}
