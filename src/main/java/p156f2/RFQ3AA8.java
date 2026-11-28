package p156f2;

import M2.NUIvmoc;
import Tm.Ulw.WLAGPlVMjw;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Icon;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.Gyx10a;
import com.paytm.android.chat.view.AttachBottomSheet;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 extends RecyclerView.GU39Hcg {
    public com.paytm.android.chat.data.MY3jR fdmP9GD;
    public final List gmzPK;
    public final AttachBottomSheet.MY3jR njNibPNp;
    public final boolean vo5p9AUA;
    public com.paytm.android.chat.AAnYcst vskcqLTQ;
    public Q2.RFQ3AA8 xINpNt2d;
    public com.paytm.android.chat.managers.syncing.MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final NUIvmoc njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(final RFQ3AA8 rfq3aa8, NUIvmoc binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: f2.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RFQ3AA8.AAnYcst.bsO5Vo(this.njNibPNp, rfq3aa8, view);
                }
            });
        }

        public static final void bsO5Vo(AAnYcst aAnYcst, RFQ3AA8 rfq3aa8, View view) {
            MY3jR mY3jR = (MY3jR) CollectionsKt.getOrNull(rfq3aa8.gmzPK, aAnYcst.getAdapterPosition());
            if (mY3jR != null) {
                if (rfq3aa8.mTWLV().mTWLV()) {
                    if (mY3jR.rjljd6i()) {
                        rfq3aa8.njNibPNp.ajI4U(mY3jR.dUI84());
                    }
                } else if (mY3jR.rjljd6i()) {
                    rfq3aa8.njNibPNp.ajI4U(mY3jR.dUI84());
                }
            }
        }

        public final void sMxPLer(int i10, MY3jR dataHolder) {
            Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
            Context context = this.njNibPNp.getRoot().getContext();
            Intrinsics.checkNotNull(context);
            int iZ3luKc = Bv3FS.z3luKc(context, dataHolder.osx7Pl0E());
            this.njNibPNp.zYD7SXW6.setText(dataHolder.oZ7qYn());
            this.njNibPNp.zYD7SXW6.setTextColor(iZ3luKc);
            this.njNibPNp.gmzPK.setImageIcon(Icon.createWithResource(context, dataHolder.zDWsfFRp()));
            this.njNibPNp.gmzPK.setColorFilter(new PorterDuffColorFilter(Bv3FS.z3luKc(context, dataHolder.ivfTYNl()), PorterDuff.Mode.SRC_IN));
            if (i10 == this.vo5p9AUA.gmzPK.size() - 1) {
                this.njNibPNp.vo5p9AUA.setVisibility(8);
            } else {
                this.njNibPNp.vo5p9AUA.setVisibility(0);
            }
            if (this.vo5p9AUA.vo5p9AUA || this.vo5p9AUA.mTWLV().mTWLV()) {
                this.njNibPNp.zYD7SXW6.setAlpha(1.0f);
                this.njNibPNp.gmzPK.setAlpha(1.0f);
            } else {
                this.njNibPNp.zYD7SXW6.setAlpha(0.5f);
                this.njNibPNp.gmzPK.setAlpha(0.5f);
            }
            Q2.RFQ3AA8 rfq3aa8UTIfLNK0 = this.vo5p9AUA.uTIfLNK0();
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            String strELbhX59K = dataHolder.eLbhX59K();
            if (strELbhX59K == null) {
                strELbhX59K = "";
            }
            Q2.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8UTIfLNK0, itemView, strELbhX59K, true, null, 8, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final boolean dUI84;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final int ivfTYNl;
        public final int osx7Pl0E;
        public final int zDWsfFRp;

        public MY3jR(String title, int i10, String str, int i11, int i12, int i13, boolean z10) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.eszJ2B0a = title;
            this.aXYSYCVY = i10;
            this.eLbhX59K = str;
            this.zDWsfFRp = i11;
            this.ivfTYNl = i12;
            this.osx7Pl0E = i13;
            this.dUI84 = z10;
        }

        public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, String str, int i10, String str2, int i11, int i12, int i13, boolean z10, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = mY3jR.eszJ2B0a;
            }
            if ((i14 & 2) != 0) {
                i10 = mY3jR.aXYSYCVY;
            }
            if ((i14 & 4) != 0) {
                str2 = mY3jR.eLbhX59K;
            }
            if ((i14 & 8) != 0) {
                i11 = mY3jR.zDWsfFRp;
            }
            if ((i14 & 16) != 0) {
                i12 = mY3jR.ivfTYNl;
            }
            if ((i14 & 32) != 0) {
                i13 = mY3jR.osx7Pl0E;
            }
            if ((i14 & 64) != 0) {
                z10 = mY3jR.dUI84;
            }
            int i15 = i13;
            boolean z11 = z10;
            int i16 = i12;
            String str3 = str2;
            return mY3jR.eszJ2B0a(str, i10, str3, i11, i16, i15, z11);
        }

        public final String dUI84() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl && this.osx7Pl0E == mY3jR.osx7Pl0E && this.dUI84 == mY3jR.dUI84;
        }

        public final MY3jR eszJ2B0a(String title, int i10, String str, int i11, int i12, int i13, boolean z10) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new MY3jR(title, i10, str, i11, i12, i13, z10);
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31;
            String str = this.eLbhX59K;
            return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31) + Integer.hashCode(this.ivfTYNl)) * 31) + Integer.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84);
        }

        public final int ivfTYNl() {
            return this.osx7Pl0E;
        }

        public final int oZ7qYn() {
            return this.zDWsfFRp;
        }

        public final int osx7Pl0E() {
            return this.ivfTYNl;
        }

        public final boolean rjljd6i() {
            return this.dUI84;
        }

        public final int zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "DataHolder(title=" + this.eszJ2B0a + pdEt.FgyMOD + this.aXYSYCVY + ", contentDescription=" + this.eLbhX59K + ", titleResId=" + this.zDWsfFRp + ", textColor=" + this.ivfTYNl + ", iconTintColor=" + this.osx7Pl0E + ", isEnable=" + this.dUI84 + ")";
        }

        public /* synthetic */ MY3jR(String str, int i10, String str2, int i11, int i12, int i13, boolean z10, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, (i14 & 4) != 0 ? null : str2, i11, (i14 & 16) != 0 ? Gyx10a.textNeutralStrong : i12, (i14 & 32) != 0 ? Gyx10a.iconNeutralStrong : i13, (i14 & 64) != 0 ? true : z10);
        }
    }

    public RFQ3AA8(AttachBottomSheet.MY3jR listener, boolean z10) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
        this.vo5p9AUA = z10;
        this.gmzPK = new ArrayList();
        N2.MY3jR.eszJ2B0a().oZ7qYn(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.gmzPK.size();
    }

    public final com.paytm.android.chat.managers.syncing.MY3jR mTWLV() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.zYD7SXW6;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncmanager");
        return null;
    }

    public final void q1ORKN(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.gmzPK.clear();
        this.gmzPK.addAll(items);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AAnYcst holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MY3jR mY3jR = (MY3jR) CollectionsKt.getOrNull(this.gmzPK, i10);
        if (mY3jR != null) {
            holder.sMxPLer(i10, mY3jR);
        }
    }

    public final Q2.RFQ3AA8 uTIfLNK0() {
        Q2.RFQ3AA8 rfq3aa8 = this.xINpNt2d;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public AAnYcst onCreateViewHolder(ViewGroup viewGroup, int i10) {
        Intrinsics.checkNotNullParameter(viewGroup, WLAGPlVMjw.OMlTzFzrOOdPRs);
        NUIvmoc nUIvmocELbhX59K = NUIvmoc.eLbhX59K(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(nUIvmocELbhX59K, "inflate(...)");
        return new AAnYcst(this, nUIvmocELbhX59K);
    }
}
