package p701x2;

import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.bean.BehaviourType;
import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.bean.ChatType;
import com.paytm.android.chat.bean.NamingBehaviour;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final U080F eszJ2B0a;

    /* JADX INFO: renamed from: x2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C2327MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[NamingBehaviour.values().length];
            try {
                iArr[NamingBehaviour.TEMPLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NamingBehaviour.STATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public MY3jR(U080F mpcChannel) {
        Intrinsics.checkNotNullParameter(mpcChannel, "mpcChannel");
        this.eszJ2B0a = mpcChannel;
    }

    public ChatType aXYSYCVY() {
        ChatType chatType;
        ChannelMetaData channelMetaDataPXVfQS = this.eszJ2B0a.pXVfQS();
        return (channelMetaDataPXVfQS == null || (chatType = channelMetaDataPXVfQS.getChatType()) == null) ? ChatType.P2P : chatType;
    }

    public String eLbhX59K() {
        String strFIz14cTt = this.eszJ2B0a.fIz14cTt();
        return strFIz14cTt == null ? ChannelCustomType.Types.P2P.USER : strFIz14cTt;
    }

    public BehaviourType eszJ2B0a() {
        BehaviourType behaviourType;
        ChannelMetaData channelMetaDataPXVfQS = this.eszJ2B0a.pXVfQS();
        return (channelMetaDataPXVfQS == null || (behaviourType = channelMetaDataPXVfQS.getBehaviourType()) == null) ? BehaviourType.CHAT : behaviourType;
    }

    public String ivfTYNl() {
        ChannelMetaData channelMetaDataPXVfQS = this.eszJ2B0a.pXVfQS();
        String strCNOKsX = null;
        NamingBehaviour namingBehaviour = channelMetaDataPXVfQS != null ? channelMetaDataPXVfQS.getNamingBehaviour() : null;
        int i10 = namingBehaviour == null ? -1 : C2327MY3jR.eszJ2B0a[namingBehaviour.ordinal()];
        if (i10 == 1) {
            U080F u080f = this.eszJ2B0a;
            strCNOKsX = u080f.cNOKsX(u080f.zlPyDfl());
        } else if (i10 != 2) {
            ChannelMetaData channelMetaDataPXVfQS2 = this.eszJ2B0a.pXVfQS();
            if (channelMetaDataPXVfQS2 != null) {
                strCNOKsX = channelMetaDataPXVfQS2.getChannelDefaultName();
            }
        } else {
            strCNOKsX = this.eszJ2B0a.zlPyDfl();
        }
        String strGA0EO = Bv3FS.gA0EO(strCNOKsX);
        return strGA0EO == null ? "Group Chat" : strGA0EO;
    }

    public String zDWsfFRp() {
        String strSgXstV = this.eszJ2B0a.sgXstV();
        return (strSgXstV == null || StringsKt.isBlank(strSgXstV)) ? "https://assetscdn1.paytm.com/images/cinema/placeholder_group-img-square-7d64bcd0-1aa6-11ec-be07-6582d19f48be.png" : this.eszJ2B0a.sgXstV();
    }
}
