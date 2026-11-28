package p072c8;

import androidx.room.GU39Hcg;
import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HUwff implements MCUSO {
    public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(null);
    public final JQAVH aXYSYCVY;
    public final GU39Hcg eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GU39Hcg {
        @Override // androidx.room.GU39Hcg
        public /* bridge */ /* synthetic */ void bind(LNd998w lNd998w, Object obj) {
            p072c8.MY3jR.eszJ2B0a(obj);
            eszJ2B0a(lNd998w, null);
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "UPDATE OR REPLACE `pb_payee_info` SET `id` = ?,`payeeInfoId` = ?,`name` = ?,`nickName` = ?,`isDirty` = ?,`isDeleted` = ?,`type` = ?,`version` = ?,`imageUrl` = ? WHERE `id` = ?";
        }

        public void eszJ2B0a(LNd998w statement, FjjWA4N entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            throw null;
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
            return "INSERT OR REPLACE INTO `pb_payee_info` (`id`,`payeeInfoId`,`name`,`nickName`,`isDirty`,`isDeleted`,`type`,`version`,`imageUrl`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
        }

        public void eszJ2B0a(LNd998w statement, FjjWA4N entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List eszJ2B0a() {
            return CollectionsKt.emptyList();
        }

        public RFQ3AA8() {
        }
    }

    public HUwff(Qq2TyU2J __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.eszJ2B0a = __db;
        this.aXYSYCVY = new MY3jR();
        this.eLbhX59K = new AAnYcst();
    }
}
