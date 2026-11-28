package V2;

import I2.UserInfoByIdsData;
import android.text.TextUtils;
import com.paytm.android.chat.utils.AppUtilKt;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: renamed from: V2.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0207AAnYcst extends AAnYcst {
        public final U080F aXYSYCVY;
        public final Map eLbhX59K;
        public final boolean zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0207AAnYcst(U080F channel, Map channelChatPayeeUsers, boolean z10) {
            super(null);
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(channelChatPayeeUsers, "channelChatPayeeUsers");
            this.aXYSYCVY = channel;
            this.eLbhX59K = channelChatPayeeUsers;
            this.zDWsfFRp = z10;
        }

        public final U080F eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final boolean ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final Map zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AAnYcst {
        public static final LNd998w aXYSYCVY = new LNd998w();

        public LNd998w() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst aXYSYCVY(String responseString, int i10, boolean z10) {
            Intrinsics.checkNotNullParameter(responseString, "responseString");
            Lx1jI lx1jI = (Lx1jI) AppUtilKt.sMxPLer().fromJson(responseString, Lx1jI.class);
            if (!Intrinsics.areEqual(lx1jI.getMSuccess(), Boolean.TRUE)) {
                return new RFQ3AA8(lx1jI.getMResultMessage());
            }
            Lx1jI.MY3jR data = lx1jI.getData();
            if (data == null) {
                return LNd998w.aXYSYCVY;
            }
            String channelUrl = data.getChannelUrl();
            U080F u080fEszJ2B0a = !TextUtils.isEmpty(data.getChannelData()) ? eszJ2B0a(data) : null;
            UserInfoByIdsData userInfoByUserIdResponse = data.getUserInfoByUserIdResponse();
            Map<String, com.paytm.android.chat.bean.jsonbean.U080F> userDTOMap = userInfoByUserIdResponse != null ? userInfoByUserIdResponse.getUserDTOMap() : null;
            if (channelUrl == null || u080fEszJ2B0a == null || userDTOMap == null) {
                return userDTOMap != null ? new N1vNRFSd(userDTOMap) : new RFQ3AA8("User or channel not present");
            }
            Boolean isFirstTimeChannel = data.getIsFirstTimeChannel();
            return new C0207AAnYcst(u080fEszJ2B0a, userDTOMap, isFirstTimeChannel != null ? isFirstTimeChannel.booleanValue() : false);
        }

        public final U080F eszJ2B0a(Lx1jI.MY3jR mY3jR) {
            ChatChannelData chatChannelData;
            String channelData = mY3jR.getChannelData();
            if (channelData == null || (chatChannelData = (ChatChannelData) AppUtilKt.sMxPLer().fromJson(channelData, ChatChannelData.class)) == null) {
                return null;
            }
            return U080F.pXVfQS.eszJ2B0a(chatChannelData);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AAnYcst {
        public final Map aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Map channelChatPayeeUsers) {
            super(null);
            Intrinsics.checkNotNullParameter(channelChatPayeeUsers, "channelChatPayeeUsers");
            this.aXYSYCVY = channelChatPayeeUsers;
        }

        public final Map eLbhX59K() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public final String aXYSYCVY;

        public RFQ3AA8(String str) {
            super(null);
            this.aXYSYCVY = str;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RFQ3AA8 aXYSYCVY() {
        if (this instanceof RFQ3AA8) {
            return (RFQ3AA8) this;
        }
        return null;
    }

    public final C0207AAnYcst eszJ2B0a() {
        if (this instanceof C0207AAnYcst) {
            return (C0207AAnYcst) this;
        }
        return null;
    }

    public AAnYcst() {
    }
}
