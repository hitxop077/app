package V9;

import Z9.KeEzd6Yp;
import Z9.N5qkh45;
import Z9.Ncz6mJ;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Language;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW extends RecyclerView.GU39Hcg {
    public static HicDZW fdmP9GD;
    public final int gmzPK;
    public final ArrayList njNibPNp;
    public final String vo5p9AUA;
    public final ArrayList xINpNt2d;
    public final int zYD7SXW6;

    public HicDZW(ArrayList data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.njNibPNp = data;
        this.vo5p9AUA = "CustomAdapters";
        fdmP9GD = this;
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        this.gmzPK = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_itemview_fixable_issues_for_rv", "layout", NVYHbAY.yDLVZ().getPackageName());
        this.zYD7SXW6 = NVYHbAY.yDLVZ().getResources().getIdentifier("ap_orange", "color", NVYHbAY.yDLVZ().getPackageName());
        this.xINpNt2d = CollectionsKt.arrayListOf(Integer.valueOf(rjljd6i("ap_tv_item_view_issue_title")), Integer.valueOf(rjljd6i("ap_tv_item_view_short_description")), Integer.valueOf(rjljd6i("ap_btn_item_view_fix_issue")), Integer.valueOf(rjljd6i("ap_iv_info")));
    }

    public static final void qLLw0g(HicDZW this$0, int i10, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LogUtil logUtil = LogUtil.INSTANCE;
        String str = this$0.vo5p9AUA;
        logUtil.getClass();
        CuakH3s9 cuakH3s9 = CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        cuakH3s9.e13FQ6((Response) this$0.njNibPNp.get(i10));
        N5qkh45 n5qkh45 = KeEzd6Yp.uTIfLNK0;
        Integer vulnerabilityCode = ((Response) this$0.njNibPNp.get(i10)).getVulnerabilityCode();
        Intrinsics.checkNotNull(vulnerabilityCode);
        if (((Boolean) n5qkh45.invoke(vulnerabilityCode)).booleanValue()) {
            D4KLUvX.eszJ2B0a();
            try {
                RadioGroup radioGroup = CuakH3s9.eImdmIyv;
                Button button = null;
                if (radioGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("radioGroupContainer");
                    radioGroup = null;
                }
                radioGroup.clearCheck();
                Button button2 = CuakH3s9.sMxPLer;
                if (button2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSkipIssue");
                } else {
                    button = button2;
                }
                button.setEnabled(false);
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "RecyclerViewInteractor", e10.toString(), null, 4, null);
            }
        }
    }

    public static final void uTIfLNK0(Response itemsViewModel, View view) {
        Intrinsics.checkNotNullParameter(itemsViewModel, "$itemsViewModel");
        CuakH3s9 cuakH3s9 = CuakH3s9.rjljd6i;
        Intrinsics.checkNotNull(cuakH3s9);
        cuakH3s9.pXVfQS(itemsViewModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(MCUSO holder, final int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            final Response response = (Response) this.njNibPNp.get(i10);
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Language languageOsx7Pl0E = Ncz6mJ.osx7Pl0E((Response) this.njNibPNp.get(i10));
            if (Intrinsics.areEqual(response.getVulnerabilityActionRequired(), NativeInteractor.INSTANCE.str37())) {
                LogUtil logUtil = LogUtil.INSTANCE;
                response.getVulnerabilityCode();
                response.getVulnerabilityActionRequired();
                logUtil.getClass();
                holder.njNibPNp.setText(languageOsx7Pl0E.getTitle());
                holder.vo5p9AUA.setText(languageOsx7Pl0E.getShortdescription());
                TextView textView = holder.vo5p9AUA;
                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                textView.setTextColor(NVYHbAY.yDLVZ().getColor(this.zYD7SXW6));
                if (IDClkQ0.aXYSYCVY(response)) {
                    holder.gmzPK.setVisibility(0);
                    holder.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: V9.W7Cnq5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            HicDZW.uTIfLNK0(response, view);
                        }
                    });
                } else {
                    holder.gmzPK.setVisibility(8);
                }
                holder.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: V9.GU39Hcg
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HicDZW.qLLw0g(this.njNibPNp, i10, view);
                    }
                });
            }
            ArrayList arrayList = CuakH3s9.eLbhX59K;
            D4KLUvX.zDWsfFRp();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, this.vo5p9AUA, e10.toString(), null, 4, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.gmzPK, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new MCUSO(viewInflate, this.xINpNt2d);
    }

    public final void q1ORKN(Response itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        try {
            int size = this.njNibPNp.size();
            for (int i10 = 0; i10 < size; i10++) {
                HicDZW hicDZW = CuakH3s9.q1ORKN;
                Intrinsics.checkNotNull(hicDZW);
                hicDZW.notifyItemRemoved(i10);
                HicDZW hicDZW2 = CuakH3s9.q1ORKN;
                Intrinsics.checkNotNull(hicDZW2);
                hicDZW2.notifyItemRangeChanged(i10, this.njNibPNp.size());
                HicDZW hicDZW3 = CuakH3s9.q1ORKN;
                Intrinsics.checkNotNull(hicDZW3);
                hicDZW3.notifyDataSetChanged();
                if (Intrinsics.areEqual(itemData.getVulnerabilityCode(), ((Response) this.njNibPNp.get(i10)).getVulnerabilityCode())) {
                    HicDZW hicDZW4 = CuakH3s9.q1ORKN;
                    Intrinsics.checkNotNull(hicDZW4);
                    hicDZW4.notifyDataSetChanged();
                    HicDZW hicDZW5 = CuakH3s9.q1ORKN;
                    Intrinsics.checkNotNull(hicDZW5);
                    hicDZW5.notifyItemRangeChanged(i10, this.njNibPNp.size());
                    HicDZW hicDZW6 = fdmP9GD;
                    Intrinsics.checkNotNull(hicDZW6);
                    hicDZW6.zPJpxWz(i10, itemData);
                    return;
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, this.vo5p9AUA, e10.toString(), null, 4, null);
        }
    }

    public final int rjljd6i(String str) {
        try {
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            return NVYHbAY.yDLVZ().getResources().getIdentifier(str, "id", NVYHbAY.yDLVZ().getPackageName());
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, this.vo5p9AUA, e10.toString(), null, 4, null);
            return 0;
        }
    }

    public final void zPJpxWz(int i10, Response item) {
        Intrinsics.checkNotNullParameter(item, "item");
        try {
            this.njNibPNp.remove(i10);
            notifyItemRemoved(i10);
            notifyItemRangeChanged(i10, this.njNibPNp.size());
            if (CuakH3s9.zPJpxWz.size() == 0) {
                BottomSheetDialog bottomSheetDialog = CuakH3s9.ivfTYNl;
                Intrinsics.checkNotNull(bottomSheetDialog);
                if (bottomSheetDialog.isShowing()) {
                    BottomSheetDialog bottomSheetDialog2 = CuakH3s9.ivfTYNl;
                    Intrinsics.checkNotNull(bottomSheetDialog2);
                    bottomSheetDialog2.dismiss();
                }
            }
            Integer vulnerabilityCode = item.getVulnerabilityCode();
            Intrinsics.checkNotNull(vulnerabilityCode);
            vulnerabilityCode.getClass();
            try {
                CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                if (copyOnWriteArrayList.contains(vulnerabilityCode)) {
                    copyOnWriteArrayList.remove(vulnerabilityCode);
                }
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, this.vo5p9AUA, e10.toString(), null, 4, null);
            }
            RecyclerView recyclerView = CuakH3s9.zDWsfFRp;
            if (recyclerView != null) {
                Intrinsics.checkNotNull(recyclerView);
                recyclerView.setItemViewCacheSize(1000);
            }
            notifyItemRemoved(i10);
            notifyItemRangeChanged(i10, this.njNibPNp.size());
        } catch (Exception e11) {
            LogUtil.error$default(LogUtil.INSTANCE, this.vo5p9AUA, e11.toString(), null, 4, null);
        }
    }
}
