package p072c8;

import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class UjGBKKw implements I1KGSb0S {
    public static final AAnYcst eLbhX59K = new AAnYcst(null);
    public final JQAVH aXYSYCVY;
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List eszJ2B0a() {
            return CollectionsKt.emptyList();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        @Override // androidx.room.JQAVH
        public /* bridge */ /* synthetic */ void bind(LNd998w lNd998w, Object obj) {
            p072c8.MY3jR.eszJ2B0a(obj);
            eszJ2B0a(lNd998w, null);
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_configuration_table` (`id`,`timestamp`,`type`,`fallbackEnabled`) VALUES (nullif(?, 0),?,?,?)";
        }

        public void eszJ2B0a(LNd998w statement, RNKsLmd entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            throw null;
        }
    }

    public UjGBKKw(Qq2TyU2J __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.eszJ2B0a = __db;
        this.aXYSYCVY = new MY3jR();
    }
}
