package xu;

import Z9.ANa7XE;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ListOfUnsecuredApps;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class N1vNRFSd extends RecyclerView.GU39Hcg {
    public final ArrayList fdmP9GD;
    public final MY3jR gmzPK;
    public final String njNibPNp;
    public final Response vo5p9AUA;
    public final int xINpNt2d;
    public final GU39Hcg zYD7SXW6;

    public N1vNRFSd(Response rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        this.njNibPNp = "AppBlackListingCustomAdapter";
        this.vo5p9AUA = rule;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        this.gmzPK = new MY3jR(NVYHbAY.yDLVZ());
        this.zYD7SXW6 = new GU39Hcg();
        this.xINpNt2d = NVYHbAY.yDLVZ().getResources().getIdentifier("app_list_alert_item_view", "layout", NVYHbAY.yDLVZ().getPackageName());
        this.fdmP9GD = new ArrayList();
    }

    public static final void zPJpxWz(N1vNRFSd n1vNRFSd, Jg4Z0Io9 jg4Z0Io9, ListOfUnsecuredApps listOfUnsecuredApps) {
        jg4Z0Io9.njNibPNp.setText(listOfUnsecuredApps.getAppIName());
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        int identifier = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_appNameTextColor", "color", NVYHbAY.yDLVZ().getPackageName());
        if (identifier != 0) {
            jg4Z0Io9.njNibPNp.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(NVYHbAY.yDLVZ(), identifier));
        }
        jg4Z0Io9.vo5p9AUA.setImageDrawable(listOfUnsecuredApps.getAppIcon());
        if ((Intrinsics.areEqual(listOfUnsecuredApps.getTypeOfPermission(), "isAnyInstalledAppHaveAccessibilityPermission") || Intrinsics.areEqual(listOfUnsecuredApps.getTypeOfPermission(), "isAdminPermissionEnable")) && ANa7XE.pGHyP()) {
            jg4Z0Io9.njNibPNp.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        }
        n1vNRFSd.zYD7SXW6.eLbhX59K(jg4Z0Io9, listOfUnsecuredApps);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final int getItemCount() {
        return this.fdmP9GD.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        Jg4Z0Io9 holder = (Jg4Z0Io9) gMtmhHQ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = (String) CollectionsKt.getOrNull(this.fdmP9GD, i10);
        if (str == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new AAnYcst(this, str, holder, null), 3, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.xINpNt2d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new Jg4Z0Io9(viewInflate);
    }

    public final ArrayList rjljd6i() {
        return this.fdmP9GD;
    }
}
