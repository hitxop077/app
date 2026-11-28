package p197gd;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.databinding.MultipleItemDynamicModuleLoaderBinding;
import net.one97.paytm.databinding.SingleItemDynamicModuleLoaderBinding;
import net.one97.paytm.databinding.SingleItemFullscreenDynamicModuleLoaderBinding;
import net.one97.paytm.dynamicModule.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class JQAVH extends RecyclerView.GU39Hcg {
    public Activity fdmP9GD;
    public String vskcqLTQ;
    public Context zYD7SXW6;
    public int njNibPNp = 0;
    public int vo5p9AUA = 1;
    public long gmzPK = 0;
    public ArrayList xINpNt2d = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RecyclerView.GMtmhHQ {
        public SingleItemFullscreenDynamicModuleLoaderBinding njNibPNp;

        public AAnYcst(View view) {
            super(view);
            this.njNibPNp = (SingleItemFullscreenDynamicModuleLoaderBinding) W7Cnq5.eszJ2B0a(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends RecyclerView.GMtmhHQ {
        public MultipleItemDynamicModuleLoaderBinding njNibPNp;

        public MY3jR(View view) {
            super(view);
            this.njNibPNp = (MultipleItemDynamicModuleLoaderBinding) W7Cnq5.eszJ2B0a(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public SingleItemDynamicModuleLoaderBinding njNibPNp;

        public RFQ3AA8(View view) {
            super(view);
            this.njNibPNp = (SingleItemDynamicModuleLoaderBinding) W7Cnq5.eszJ2B0a(view);
        }
    }

    public JQAVH(Context context, Activity activity, String str) {
        this.zYD7SXW6 = context;
        this.fdmP9GD = activity;
        this.vskcqLTQ = str;
    }

    public final void bsO5Vo(ImageView imageView, int i10) {
        try {
            imageView.setImageDrawable(j7p73.W7Cnq5.aXYSYCVY(imageView.getContext().getResources(), i10, null));
        } catch (Resources.NotFoundException unused) {
            imageView.setImageDrawable(imageView.getContext().getDrawable(i10));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.xINpNt2d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        if (i10 == 0) {
            return getItemCount() > 1 ? this.vo5p9AUA : this.njNibPNp;
        }
        return this.vo5p9AUA;
    }

    public final /* synthetic */ void jAM6dcNA(View view) {
        this.fdmP9GD.finish();
    }

    public final int mTWLV(String str) {
        for (int i10 = 0; i10 < this.xINpNt2d.size(); i10++) {
            if (((U080F) this.xINpNt2d.get(i10)).osx7Pl0E().equalsIgnoreCase(str)) {
                return i10;
            }
        }
        return -1;
    }

    public void n84TFkA9() {
        this.xINpNt2d = net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().mTWLV();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        final U080F u080f = (U080F) this.xINpNt2d.get(i10);
        if (gMtmhHQ instanceof RFQ3AA8) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) gMtmhHQ;
            rfq3aa8.njNibPNp.tvTitle.setText(u080f.qLLw0g());
            bsO5Vo(rfq3aa8.njNibPNp.ivIcon, u080f.ivfTYNl());
            if (u080f.q1ORKN()) {
                rfq3aa8.njNibPNp.llFailed.setVisibility(0);
                rfq3aa8.njNibPNp.rlSuccess.setVisibility(4);
                rfq3aa8.njNibPNp.tvFailed.setText(u080f.zPJpxWz());
                rfq3aa8.njNibPNp.tvRetry.setOnClickListener(new View.OnClickListener() { // from class: gd.XbU7b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.njNibPNp.rJCQt16(u080f, view);
                    }
                });
                return;
            }
            rfq3aa8.njNibPNp.llFailed.setVisibility(4);
            rfq3aa8.njNibPNp.rlSuccess.setVisibility(0);
            if (u080f.uTIfLNK0()) {
                rfq3aa8.njNibPNp.pbDownload.setIndeterminate(true);
                rfq3aa8.njNibPNp.tvDownloadPercent.setText("");
                return;
            }
            rfq3aa8.njNibPNp.pbDownload.setIndeterminate(false);
            rfq3aa8.njNibPNp.pbDownload.setProgress(u080f.eszJ2B0a());
            rfq3aa8.njNibPNp.tvDownloadPercent.setText(u080f.eszJ2B0a() + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            return;
        }
        if (gMtmhHQ instanceof AAnYcst) {
            AAnYcst aAnYcst = (AAnYcst) gMtmhHQ;
            if (this.vskcqLTQ.equalsIgnoreCase(N1vNRFSd.aXYSYCVY)) {
                aAnYcst.njNibPNp.llBack.setVisibility(0);
                aAnYcst.njNibPNp.llBack.setOnClickListener(new View.OnClickListener() { // from class: gd.W7Cnq5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.njNibPNp.jAM6dcNA(view);
                    }
                });
            } else {
                aAnYcst.njNibPNp.llBack.setVisibility(8);
            }
            aAnYcst.njNibPNp.tvTitle.setText(u080f.qLLw0g());
            bsO5Vo(aAnYcst.njNibPNp.ivIcon, u080f.ivfTYNl());
            if (u080f.q1ORKN()) {
                aAnYcst.njNibPNp.llFailed.setVisibility(0);
                aAnYcst.njNibPNp.rlSuccess.setVisibility(4);
                aAnYcst.njNibPNp.tvFailed.setText(u080f.zPJpxWz());
                aAnYcst.njNibPNp.tvRetry.setOnClickListener(new View.OnClickListener() { // from class: gd.GU39Hcg
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.njNibPNp.rtsRj(u080f, view);
                    }
                });
                return;
            }
            aAnYcst.njNibPNp.llFailed.setVisibility(4);
            aAnYcst.njNibPNp.rlSuccess.setVisibility(0);
            if (u080f.uTIfLNK0()) {
                aAnYcst.njNibPNp.pbDownload.setIndeterminate(true);
                aAnYcst.njNibPNp.tvDownloadPercent.setText("");
                return;
            }
            aAnYcst.njNibPNp.pbDownload.setIndeterminate(false);
            aAnYcst.njNibPNp.pbDownload.setProgress(u080f.eszJ2B0a());
            aAnYcst.njNibPNp.tvDownloadPercent.setText(u080f.eszJ2B0a() + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
            return;
        }
        MY3jR mY3jR = (MY3jR) gMtmhHQ;
        mY3jR.njNibPNp.tvTitle.setText(u080f.qLLw0g());
        bsO5Vo(mY3jR.njNibPNp.ivIcon, u080f.ivfTYNl());
        if (u080f.q1ORKN()) {
            mY3jR.njNibPNp.tvFailed.setVisibility(0);
            mY3jR.njNibPNp.tvRetry.setVisibility(0);
            mY3jR.njNibPNp.pbDownload.setVisibility(8);
            mY3jR.njNibPNp.tvDownloadPercent.setVisibility(8);
            mY3jR.njNibPNp.tvFailed.setText(u080f.zPJpxWz());
            mY3jR.njNibPNp.tvRetry.setOnClickListener(new View.OnClickListener() { // from class: gd.HicDZW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.oyaOvpOs(u080f, view);
                }
            });
            return;
        }
        mY3jR.njNibPNp.tvFailed.setVisibility(8);
        mY3jR.njNibPNp.tvRetry.setVisibility(8);
        mY3jR.njNibPNp.pbDownload.setVisibility(0);
        mY3jR.njNibPNp.tvDownloadPercent.setVisibility(0);
        if (u080f.uTIfLNK0()) {
            mY3jR.njNibPNp.pbDownload.setIndeterminate(true);
            mY3jR.njNibPNp.tvDownloadPercent.setText("");
            return;
        }
        mY3jR.njNibPNp.pbDownload.setIndeterminate(false);
        mY3jR.njNibPNp.pbDownload.setProgress(u080f.eszJ2B0a());
        mY3jR.njNibPNp.tvDownloadPercent.setText(u080f.eszJ2B0a() + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == this.vo5p9AUA) {
            return new MY3jR(LayoutInflater.from(this.zYD7SXW6).inflate(R.layout.multiple_item_dynamic_module_loader, viewGroup, false));
        }
        return this.vskcqLTQ.equalsIgnoreCase(N1vNRFSd.eszJ2B0a) ? new RFQ3AA8(LayoutInflater.from(this.zYD7SXW6).inflate(R.layout.single_item_dynamic_module_loader, viewGroup, false)) : new AAnYcst(LayoutInflater.from(this.zYD7SXW6).inflate(R.layout.single_item_fullscreen_dynamic_module_loader, viewGroup, false));
    }

    public final /* synthetic */ void oyaOvpOs(U080F u080f, View view) {
        if (uTIfLNK0().booleanValue()) {
            return;
        }
        net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().sgXstV(u080f.osx7Pl0E(), this.fdmP9GD);
    }

    public final /* synthetic */ void rJCQt16(U080F u080f, View view) {
        if (uTIfLNK0().booleanValue()) {
            return;
        }
        net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().sgXstV(u080f.osx7Pl0E(), this.fdmP9GD);
        LNd998w.aXYSYCVY(u080f.osx7Pl0E(), "retry clicked", this.zYD7SXW6);
    }

    public final /* synthetic */ void rtsRj(U080F u080f, View view) {
        if (uTIfLNK0().booleanValue()) {
            return;
        }
        net.one97.paytm.dynamicModule.RFQ3AA8.jAM6dcNA().sgXstV(u080f.osx7Pl0E(), this.fdmP9GD);
    }

    public void sMxPLer(String str, boolean z10, String str2, int i10) {
        int iMTWLV = mTWLV(str);
        if (iMTWLV == -1) {
            return;
        }
        ((U080F) this.xINpNt2d.get(iMTWLV)).jAM6dcNA(i10 == 0 && !z10);
        ((U080F) this.xINpNt2d.get(iMTWLV)).mTWLV(z10);
        ((U080F) this.xINpNt2d.get(iMTWLV)).bsO5Vo(str2);
        ((U080F) this.xINpNt2d.get(iMTWLV)).uYRSwDm(i10);
        notifyItemChanged(iMTWLV);
    }

    public final Boolean uTIfLNK0() {
        if (SystemClock.elapsedRealtime() - this.gmzPK < 1000) {
            return Boolean.TRUE;
        }
        this.gmzPK = SystemClock.elapsedRealtime();
        return Boolean.FALSE;
    }
}
