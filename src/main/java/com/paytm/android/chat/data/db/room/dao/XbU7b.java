package com.paytm.android.chat.data.db.room.dao;

import com.paytm.android.chat.data.db.room.ChatDB;
import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends MY3jR {
    public final androidx.room.Qq2TyU2J zDWsfFRp;

    public XbU7b(ChatDB chatDB) {
        super(chatDB);
        this.zDWsfFRp = chatDB;
    }

    public static List c1pvtY() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Object jAM6dcNA(XbU7b xbU7b, List list, List list2, Continuation continuation) {
        xbU7b.getClass();
        return super.rjljd6i(list, list2, continuation);
    }

    public static /* synthetic */ Object mTWLV(XbU7b xbU7b, List list, Continuation continuation) {
        xbU7b.getClass();
        return super.ivfTYNl(list, continuation);
    }

    public static /* synthetic */ Object rJCQt16(XbU7b xbU7b, Continuation continuation) {
        xbU7b.getClass();
        return super.dUI84(continuation);
    }

    public static /* synthetic */ Object rtsRj(XbU7b xbU7b, List list, boolean z10, Continuation continuation) {
        xbU7b.getClass();
        return super.uYRSwDm(list, z10, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.MY3jR
    public Object dUI84(Continuation continuation) {
        return androidx.room.util.AAnYcst.ivfTYNl(this.zDWsfFRp, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.rJCQt16(this.njNibPNp, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.MY3jR
    public Object ivfTYNl(final List list, Continuation continuation) {
        return androidx.room.util.AAnYcst.ivfTYNl(this.zDWsfFRp, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.mTWLV(this.njNibPNp, list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.MY3jR
    public Object rjljd6i(final List list, final List list2, Continuation continuation) {
        return androidx.room.util.AAnYcst.ivfTYNl(this.zDWsfFRp, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.jAM6dcNA(this.njNibPNp, list, list2, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.MY3jR
    public Object uYRSwDm(final List list, final boolean z10, Continuation continuation) {
        return androidx.room.util.AAnYcst.ivfTYNl(this.zDWsfFRp, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.rtsRj(this.njNibPNp, list, z10, (Continuation) obj);
            }
        }, continuation);
    }
}
