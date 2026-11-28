package p614u3;

import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String title) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.eszJ2B0a = title;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Header(title=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: u3.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2276MY3jR extends MY3jR {
        public final String aXYSYCVY;
        public final Pair eLbhX59K;
        public final MPCChatChannel eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2276MY3jR(MPCChatChannel chat, String preview, Pair avatarColors) {
            super(null);
            Intrinsics.checkNotNullParameter(chat, "chat");
            Intrinsics.checkNotNullParameter(preview, "preview");
            Intrinsics.checkNotNullParameter(avatarColors, "avatarColors");
            this.eszJ2B0a = chat;
            this.aXYSYCVY = preview;
            this.eLbhX59K = avatarColors;
        }

        public final MPCChatChannel aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2276MY3jR)) {
                return false;
            }
            C2276MY3jR c2276MY3jR = (C2276MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c2276MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c2276MY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, c2276MY3jR.eLbhX59K);
        }

        public final Pair eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "ChatItem(chat=" + this.eszJ2B0a + ", preview=" + this.aXYSYCVY + ", avatarColors=" + this.eLbhX59K + ")";
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
