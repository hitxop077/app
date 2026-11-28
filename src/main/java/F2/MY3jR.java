package F2;

import V2.ChatChannelData;
import V2.LastMessage;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.android.chat.Bv3FS;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final ChatChannelData eszJ2B0a;
        public final String ivfTYNl;
        public final String zDWsfFRp;

        public AAnYcst(ChatChannelData channelData) {
            String strFk0tr;
            Object objM429constructorimpl;
            String strAXYSYCVY;
            List listSplit$default;
            Map<String, Object> data;
            Map<String, Object> data2;
            Map<String, Object> data3;
            Intrinsics.checkNotNullParameter(channelData, "channelData");
            this.eszJ2B0a = channelData;
            LastMessage lastMessage = channelData.getLastMessage();
            this.aXYSYCVY = (lastMessage == null || (data3 = lastMessage.getData()) == null) ? null : Bv3FS.fk0tr(data3, "bcK");
            LastMessage lastMessage2 = channelData.getLastMessage();
            this.eLbhX59K = (lastMessage2 == null || (data2 = lastMessage2.getData()) == null) ? null : Bv3FS.fk0tr(data2, "bcV");
            LastMessage lastMessage3 = channelData.getLastMessage();
            if (lastMessage3 == null || (data = lastMessage3.getData()) == null) {
                strFk0tr = null;
            } else {
                strFk0tr = Bv3FS.fk0tr(data, "uniqueKey");
                String strFk0tr2 = Bv3FS.fk0tr(data, "localUUID");
                String messageId = channelData.getLastMessage().getMessageId();
                if (strFk0tr == null) {
                    strFk0tr = strFk0tr2 == null ? messageId : strFk0tr2;
                }
            }
            this.zDWsfFRp = strFk0tr;
            try {
                Result.Companion companion = Result.INSTANCE;
                String channelId = channelData.getChannelId();
                String str = (channelId == null || (listSplit$default = StringsKt.split$default((CharSequence) channelId, new String[]{"_"}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.lastOrNull(listSplit$default);
                if (str == null || StringsKt.isBlank(str)) {
                    strAXYSYCVY = aXYSYCVY();
                } else {
                    strAXYSYCVY = aXYSYCVY() + str;
                }
                objM429constructorimpl = Result.m429constructorimpl(strAXYSYCVY);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            this.ivfTYNl = (String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }

        @Override // F2.MY3jR
        public String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        @Override // F2.MY3jR
        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public final String ivfTYNl() {
            return this.ivfTYNl;
        }

        public final ChatChannelData zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return tqdchUKWAvwgVj.ZmaLMcyeQzUG + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final Map eszJ2B0a;
        public final String zDWsfFRp;

        public LNd998w(Map upiLiteData) {
            Intrinsics.checkNotNullParameter(upiLiteData, "upiLiteData");
            this.eszJ2B0a = upiLiteData;
            this.aXYSYCVY = Bv3FS.fk0tr(upiLiteData, "bcK");
            this.eLbhX59K = Bv3FS.fk0tr(upiLiteData, "bcV");
            this.zDWsfFRp = Bv3FS.fk0tr(upiLiteData, "uniqueKey");
        }

        @Override // F2.MY3jR
        public String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        @Override // F2.MY3jR
        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "UPILiteEvent(upiLiteData=" + this.eszJ2B0a + ")";
        }

        public final Map zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: renamed from: F2.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0042MY3jR implements MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final Map eszJ2B0a;
        public final String zDWsfFRp;

        public C0042MY3jR(Map genericData) {
            Intrinsics.checkNotNullParameter(genericData, "genericData");
            this.eszJ2B0a = genericData;
            this.aXYSYCVY = Bv3FS.fk0tr(genericData, "bcK");
            this.eLbhX59K = Bv3FS.fk0tr(genericData, "bcV");
            this.zDWsfFRp = Bv3FS.fk0tr(genericData, "uniqueKey");
        }

        @Override // F2.MY3jR
        public String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0042MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C0042MY3jR) obj).eszJ2B0a);
        }

        @Override // F2.MY3jR
        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "GenericEvent(genericData=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final Map eszJ2B0a;
        public final String zDWsfFRp;

        public RFQ3AA8(Map upiCollectData) {
            Intrinsics.checkNotNullParameter(upiCollectData, "upiCollectData");
            this.eszJ2B0a = upiCollectData;
            this.aXYSYCVY = Bv3FS.fk0tr(upiCollectData, "bcK");
            this.eLbhX59K = Bv3FS.fk0tr(upiCollectData, "bcV");
            this.zDWsfFRp = Bv3FS.fk0tr(upiCollectData, "uniqueKey");
        }

        @Override // F2.MY3jR
        public String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        @Override // F2.MY3jR
        public String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "UPICollectEvent(upiCollectData=" + this.eszJ2B0a + ")";
        }

        public final Map zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    String aXYSYCVY();

    String eszJ2B0a();
}
