package com.paytm.android.chat.data.db.room.dao;

import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EfnyevO implements HTDmd {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.GU39Hcg eLbhX59K = new AAnYcst();
    public final androidx.room.Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.room.GU39Hcg {
        public AAnYcst() {
        }

        @Override // androidx.room.GU39Hcg
        public /* bridge */ /* synthetic */ void bind(subv8.LNd998w lNd998w, Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            eszJ2B0a(lNd998w, null);
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "UPDATE OR REPLACE `TBL_MESSAGE_HISTORY` SET `channelUrl` = ?,`latestMessageId` = ?,`latestMessageTs` = ?,`oldestMessageId` = ?,`oldestMessageTs` = ? WHERE `channelUrl` = ?";
        }

        public void eszJ2B0a(subv8.LNd998w lNd998w, p552s2.AAnYcst aAnYcst) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public /* bridge */ /* synthetic */ void bind(subv8.LNd998w lNd998w, Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            eszJ2B0a(lNd998w, null);
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `TBL_MESSAGE_HISTORY` (`channelUrl`,`latestMessageId`,`latestMessageTs`,`oldestMessageId`,`oldestMessageTs`) VALUES (?,?,?,?,?)";
        }

        public void eszJ2B0a(subv8.LNd998w lNd998w, p552s2.AAnYcst aAnYcst) {
            throw null;
        }
    }

    public EfnyevO(androidx.room.Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Unit aXYSYCVY(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM tbl_message_history WHERE channelUrl = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.iQJlO();
            Unit unit = Unit.INSTANCE;
            lNd998wIqeJCB.close();
            return unit;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static List eLbhX59K() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.paytm.android.chat.data.db.room.dao.HTDmd
    public Object eszJ2B0a(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.GJpNs6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EfnyevO.aXYSYCVY(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }
}
