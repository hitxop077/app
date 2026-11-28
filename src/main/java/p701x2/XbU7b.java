package p701x2;

import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ ChatPayeeUser eszJ2B0a(XbU7b xbU7b, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getChatPayeeUser");
            }
            if ((i10 & 1) != 0) {
                str = null;
            }
            return xbU7b.q1ORKN(str);
        }
    }

    ChatPayeeUser q1ORKN(String str);
}
