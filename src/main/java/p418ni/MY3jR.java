package p418ni;

import Ig.Instrument;
import Jg.UthSearchFilterMetaDataModel;
import Mg.H8UuVVi;
import Mg.Jg4Z0Io9;
import Mg.JmXmcSi;
import Mg.PaymentHistoryTransactionItems;
import Mg.U080F;
import Mg.W7Cnq5;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.JQAVH;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.ZTkvew3;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.common.compose.FtzTzIH2;
import net.one97.paytm.passbook.common.compose.HUx1xD;
import net.one97.paytm.passbook.uthlisting.ui.viewholder.AXWzg4r;
import net.one97.paytm.passbook.uthlisting.ui.viewholder.AliKj1I;
import net.one97.paytm.passbook.uthlisting.ui.viewholder.EY5bX;
import net.one97.paytm.passbook.uthlisting.ui.viewholder.GMtmhHQ;
import net.one97.paytm.passbook.uthlisting.ui.viewholder.HicDZW;
import net.one97.paytm.passbook.uthlisting.ui.viewholder.IMpOqqn;
import net.one97.paytm.passbook.uthlisting.ui.viewholder.ItX6BnZf;
import net.one97.paytm.passbook.uthlisting.ui.viewholder.NUIvmoc;
import net.one97.paytm.passbook.uthlisting.ui.viewholder.VI3TfJlk;
import net.one97.paytm.passbook.utility.TPlO3;
import p447oi.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR extends RecyclerView.GU39Hcg implements Lx1jI.MY3jR {
    public NUIvmoc bBHqyf;
    public net.one97.paytm.passbook.customview.MY3jR cOkM2;
    public net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR ca3iT;
    public ArrayList dNE3s;
    public final boolean fdmP9GD;
    public final boolean gmzPK;
    public final Set gzG2nSGx;
    public boolean i2VlO;
    public boolean kEFka3;
    public ZTkvew3 lw3QOa;
    public final List nhkrxQ;
    public InterfaceC2132MY3jR njNibPNp;
    public RecyclerView pz7TsV;
    public boolean qLTwSRg;
    public final QLaNltKD sRtu3PUY;
    public final boolean vo5p9AUA;
    public final boolean vskcqLTQ;
    public final String xINpNt2d;
    public ArrayList xnFvJEz;
    public final FtzTzIH2 ytgMq;
    public final boolean zYD7SXW6;
    public ArrayList zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements GMtmhHQ.AAnYcst {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.GMtmhHQ.AAnYcst
        public void eszJ2B0a() {
            InterfaceC2132MY3jR interfaceC2132MY3jR = MY3jR.this.njNibPNp;
            if (interfaceC2132MY3jR != null) {
                InterfaceC2132MY3jR.C2133MY3jR.aXYSYCVY(interfaceC2132MY3jR, 0, false, 0, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AliKj1I.AAnYcst {
        public RFQ3AA8() {
        }

        @Override // net.one97.paytm.passbook.uthlisting.ui.viewholder.AliKj1I.AAnYcst
        public void onShowMoreClicked() {
            MY3jR.this.njNibPNp.onShowMoreClicked();
        }
    }

    public /* synthetic */ MY3jR(InterfaceC2132MY3jR interfaceC2132MY3jR, boolean z10, boolean z11, boolean z12, String str, boolean z13, boolean z14, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2132MY3jR, z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? CJRConstants.PASS_UTH_SOURCE_SCREEN_PASSBOOK_LANDING : str, (i10 & 32) != 0 ? false : z13, (i10 & 64) != 0 ? false : z14);
    }

    public static /* synthetic */ void rJCQt16(MY3jR mY3jR, List list, NUIvmoc nUIvmoc, ZTkvew3 zTkvew3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            zTkvew3 = null;
        }
        mY3jR.mTWLV(list, nUIvmoc, zTkvew3);
    }

    @Override // oi.Lx1jI.MY3jR
    public int aXYSYCVY(int i10) {
        if (!this.qLTwSRg) {
            return -1;
        }
        while (!eLbhX59K(i10)) {
            i10--;
            if (i10 < 0) {
                return 0;
            }
        }
        return i10;
    }

    public final boolean bsO5Vo(int i10) {
        int i11 = i10 + 1;
        return i11 < this.dNE3s.size() && ((U080F) this.dNE3s.get(i11)).zDWsfFRp() == 0;
    }

    public final int c1pvtY() {
        int size = this.xnFvJEz.size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                if (this.gzG2nSGx.contains(Integer.valueOf(((U080F) this.xnFvJEz.get(size)).zDWsfFRp()))) {
                    return size;
                }
                if (i10 >= 0) {
                    size = i10;
                }
            }
        }
        return -1;
    }

    public final void eImdmIyv(U080F item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int iIndexOf = this.dNE3s.indexOf(item);
        int iIndexOf2 = this.dNE3s.indexOf(item) + this.zigsCJW.size();
        notifyItemRemoved(iIndexOf2);
        this.dNE3s.remove(item);
        this.xnFvJEz.remove(item);
        notifyItemChanged(iIndexOf2);
        int size = this.dNE3s.size();
        int i10 = iIndexOf - 1;
        if (i10 < 0 || i10 >= size || ((U080F) this.dNE3s.get(i10)).zDWsfFRp() != 0) {
            return;
        }
        Object obj = this.dNE3s.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        U080F u080f = (U080F) obj;
        if (iIndexOf < 0 || iIndexOf >= this.dNE3s.size() || ((U080F) this.dNE3s.get(iIndexOf)).zDWsfFRp() == 0) {
            int i11 = iIndexOf2 - 1;
            notifyItemRemoved(i11);
            this.dNE3s.remove(u080f);
            this.xnFvJEz.remove(u080f);
            notifyItemChanged(i11);
        }
    }

    @Override // oi.Lx1jI.MY3jR
    public boolean eLbhX59K(int i10) {
        int size = i10 - this.zigsCJW.size();
        if (size >= 0) {
            try {
                if (size < this.dNE3s.size() && ((U080F) this.dNE3s.get(size)).zDWsfFRp() == 0) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void eTQUrp(boolean z10) {
        this.i2VlO = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.zigsCJW.size() + this.dNE3s.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        if (i10 < 0) {
            return -1;
        }
        if (i10 < this.zigsCJW.size()) {
            return ((U080F) this.zigsCJW.get(i10)).zDWsfFRp();
        }
        if (i10 - this.zigsCJW.size() < this.dNE3s.size()) {
            return ((U080F) this.dNE3s.get(i10 - this.zigsCJW.size())).zDWsfFRp();
        }
        return -1;
    }

    public final boolean jAM6dcNA() {
        ArrayList<U080F> arrayList = this.dNE3s;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (U080F u080f : arrayList) {
            if (u080f.zDWsfFRp() == 1 || u080f.zDWsfFRp() == 0 || u080f.zDWsfFRp() == 4 || u080f.zDWsfFRp() == 5) {
                return true;
            }
        }
        return false;
    }

    public final void jdF33N(U080F item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int iIndexOf = this.dNE3s.indexOf(item) + this.zigsCJW.size();
        if (iIndexOf - this.zigsCJW.size() >= 0) {
            this.dNE3s.set(iIndexOf - this.zigsCJW.size(), item);
            notifyItemChanged(iIndexOf, item);
        }
    }

    public final void mK94T() {
        this.dNE3s = new ArrayList();
        notifyDataSetChanged();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00e6 A[PHI: r6
  0x00e6: PHI (r6v15 Mg.U080F) = (r6v10 Mg.U080F), (r6v18 Mg.U080F) binds: [B:37:0x0130, B:20:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    public final void mTWLV(List list, NUIvmoc nUIvmoc, ZTkvew3 zTkvew3) {
        U080F u080fAXYSYCVY;
        Intrinsics.checkNotNullParameter(list, "list");
        this.lw3QOa = zTkvew3;
        this.dNE3s.clear();
        this.bBHqyf = nUIvmoc;
        try {
            ArrayList arrayList = this.dNE3s;
            List<U080F> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (U080F u080f : list2) {
                int iZDWsfFRp = u080f.zDWsfFRp();
                if (iZDWsfFRp == 0) {
                    JmXmcSi jmXmcSiELbhX59K = u080f.eLbhX59K();
                    W7Cnq5 w7Cnq5 = jmXmcSiELbhX59K instanceof W7Cnq5 ? (W7Cnq5) jmXmcSiELbhX59K : null;
                    if (w7Cnq5 != null) {
                        H8UuVVi spendSummaryState = w7Cnq5.getSpendSummaryState();
                        u080fAXYSYCVY = U080F.aXYSYCVY(u080f, 0, W7Cnq5.copy$default(w7Cnq5, null, 0L, spendSummaryState instanceof H8UuVVi.RFQ3AA8 ? H8UuVVi.RFQ3AA8.aXYSYCVY((H8UuVVi.RFQ3AA8) w7Cnq5.getSpendSummaryState(), null, 1, null) : spendSummaryState instanceof H8UuVVi.MY3jR ? H8UuVVi.MY3jR.aXYSYCVY((H8UuVVi.MY3jR) w7Cnq5.getSpendSummaryState(), false, null, 3, null) : w7Cnq5.getSpendSummaryState(), null, 11, null), 1, null);
                        if (u080fAXYSYCVY != null) {
                            u080f = u080fAXYSYCVY;
                        }
                    }
                } else if (iZDWsfFRp == 1) {
                    JmXmcSi jmXmcSiELbhX59K2 = u080f.eLbhX59K();
                    PaymentHistoryTransactionItems paymentHistoryTransactionItems = jmXmcSiELbhX59K2 instanceof PaymentHistoryTransactionItems ? (PaymentHistoryTransactionItems) jmXmcSiELbhX59K2 : null;
                    if (paymentHistoryTransactionItems != null) {
                        Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
                        u080fAXYSYCVY = U080F.aXYSYCVY(u080f, 0, paymentHistoryTransactionItems.copy(((-1) & 1) != 0 ? paymentHistoryTransactionItems.amount : null, ((-1) & 2) != 0 ? paymentHistoryTransactionItems.txnIndicator : null, ((-1) & 4) != 0 ? paymentHistoryTransactionItems.secondPartyInfo : null, ((-1) & 8) != 0 ? paymentHistoryTransactionItems.statusKey : null, ((-1) & 16) != 0 ? paymentHistoryTransactionItems.narration : null, ((-1) & 32) != 0 ? paymentHistoryTransactionItems.txnId : null, ((-1) & 64) != 0 ? paymentHistoryTransactionItems.txnDate : null, ((-1) & 128) != 0 ? paymentHistoryTransactionItems.sourceTxnId : null, ((-1) & 256) != 0 ? paymentHistoryTransactionItems.streamSource : null, ((-1) & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? paymentHistoryTransactionItems.maskAmount : null, ((-1) & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? paymentHistoryTransactionItems.ctasMap : null, ((-1) & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? paymentHistoryTransactionItems.docUpdatedDate : null, ((-1) & 4096) != 0 ? paymentHistoryTransactionItems.txnActionLabel : null, ((-1) & 8192) != 0 ? paymentHistoryTransactionItems.userInstrumentInfo : null, ((-1) & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? paymentHistoryTransactionItems.txnCategory : null, ((-1) & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? paymentHistoryTransactionItems.isSelfTransfer : null, ((-1) & 65536) != 0 ? paymentHistoryTransactionItems.searchableString : null, ((-1) & 131072) != 0 ? paymentHistoryTransactionItems.txnTag : null, ((-1) & 262144) != 0 ? paymentHistoryTransactionItems.isHiddenTxn : null, ((-1) & 524288) != 0 ? paymentHistoryTransactionItems.repeatPaymentUrl : null, ((-1) & 1048576) != 0 ? paymentHistoryTransactionItems.txnType : null, ((-1) & 2097152) != 0 ? paymentHistoryTransactionItems.errorCode : null, ((-1) & 4194304) != 0 ? paymentHistoryTransactionItems.remarks : null, ((-1) & 8388608) != 0 ? paymentHistoryTransactionItems.showTooltipAnim : false, ((-1) & 16777216) != 0 ? paymentHistoryTransactionItems.listingName : null, ((-1) & 33554432) != 0 ? paymentHistoryTransactionItems.logoOrder : null, ((-1) & 67108864) != 0 ? paymentHistoryTransactionItems.isListingNameUpdated : false, ((-1) & 134217728) != 0 ? paymentHistoryTransactionItems.isLogoOrderUpdated : false, ((-1) & 268435456) != 0 ? paymentHistoryTransactionItems.isAnimate : false, ((-1) & 536870912) != 0 ? paymentHistoryTransactionItems.transactionInstrument : null, ((-1) & 1073741824) != 0 ? paymentHistoryTransactionItems.dedupeCategory : 0, ((-1) & Integer.MIN_VALUE) != 0 ? paymentHistoryTransactionItems.localTxnValidity : null, (247 & 1) != 0 ? paymentHistoryTransactionItems.txnMode : 0, (247 & 2) != 0 ? paymentHistoryTransactionItems.firstPartyInfo : null, (247 & 4) != 0 ? paymentHistoryTransactionItems.message : null, (247 & 8) != 0 ? paymentHistoryTransactionItems.uthLocal : uthLocal != null ? Jg4Z0Io9.aXYSYCVY(uthLocal, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 2097151, null) : null, (247 & 16) != 0 ? paymentHistoryTransactionItems.instrumentResId : null, (247 & 32) != 0 ? paymentHistoryTransactionItems.verticalID : null, (247 & 64) != 0 ? paymentHistoryTransactionItems.metaData : null, (247 & 128) != 0 ? paymentHistoryTransactionItems.startDragAnim : false), 1, null);
                        if (u080fAXYSYCVY != null) {
                            u080f = u080fAXYSYCVY;
                        }
                    }
                }
                arrayList2.add(u080f);
            }
            arrayList.addAll(arrayList2);
        } catch (Exception unused) {
            this.dNE3s.addAll(list);
        }
        uTIfLNK0();
    }

    public final boolean n84TFkA9(int i10) {
        U080F u080f = (U080F) CollectionsKt.getOrNull(this.dNE3s, i10);
        if (u080f == null || u080f.zDWsfFRp() != 2) {
            return false;
        }
        return i10 == CollectionsKt.getLastIndex(this.dNE3s) || ((U080F) this.dNE3s.get(i10 + 1)).zDWsfFRp() != 2;
    }

    public final void nyeBEo(boolean z10) {
        this.qLTwSRg = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.pz7TsV = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            if (!(holder instanceof net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR)) {
                i10 -= this.zigsCJW.size();
            }
            if (i10 < 0) {
                return;
            }
            if (holder instanceof net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR) {
                Object obj = this.zigsCJW.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                ((net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR) holder).n84TFkA9((U080F) obj);
                return;
            }
            if (holder instanceof VI3TfJlk) {
                ((VI3TfJlk) holder).bsO5Vo(((U080F) this.dNE3s.get(i10)).eLbhX59K(), this.kEFka3, rtsRj(i10));
                return;
            }
            if (holder instanceof HicDZW) {
                Object obj2 = this.dNE3s.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                ((HicDZW) holder).sVizei(i10, (U080F) obj2, bsO5Vo(i10));
                return;
            }
            if (holder instanceof net.one97.paytm.passbook.uthlisting.ui.viewholder.Jg4Z0Io9) {
                ((net.one97.paytm.passbook.uthlisting.ui.viewholder.Jg4Z0Io9) holder).c1pvtY(((U080F) this.dNE3s.get(i10)).eLbhX59K(), this.xINpNt2d);
                return;
            }
            if (holder instanceof IMpOqqn) {
                ((IMpOqqn) holder).sMxPLer(oyaOvpOs(i10), n84TFkA9(i10));
                return;
            }
            if (holder instanceof EY5bX) {
                ((EY5bX) holder).bind();
                return;
            }
            if (holder instanceof GMtmhHQ) {
                ((GMtmhHQ) holder).bsO5Vo(((U080F) this.dNE3s.get(i10)).eLbhX59K());
                return;
            }
            if (holder instanceof AliKj1I) {
                ((AliKj1I) holder).bind();
            } else if (holder instanceof AXWzg4r) {
                ((AXWzg4r) holder).bsO5Vo(((U080F) this.dNE3s.get(i10)).eLbhX59K());
            } else if (holder instanceof ItX6BnZf) {
                ((ItX6BnZf) holder).n84TFkA9(((U080F) this.dNE3s.get(i10)).eLbhX59K());
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i10 == 0) {
            VI3TfJlk.MY3jR mY3jR = VI3TfJlk.zYD7SXW6;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            return mY3jR.eszJ2B0a(layoutInflaterFrom, parent, this.njNibPNp);
        }
        if (i10 == 1) {
            HicDZW.AAnYcst aAnYcst = HicDZW.vskcqLTQ;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            return aAnYcst.eszJ2B0a(layoutInflaterFrom, parent, this.bBHqyf, this.ytgMq, this.fdmP9GD, this.vskcqLTQ);
        }
        if (i10 == 2) {
            IMpOqqn.MY3jR mY3jR2 = IMpOqqn.zYD7SXW6;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            return mY3jR2.eszJ2B0a(layoutInflaterFrom, parent);
        }
        if (i10 == 3) {
            net.one97.paytm.passbook.uthlisting.ui.viewholder.Jg4Z0Io9.MY3jR mY3jR3 = net.one97.paytm.passbook.uthlisting.ui.viewholder.Jg4Z0Io9.zYD7SXW6;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            return mY3jR3.eszJ2B0a(layoutInflaterFrom, parent, this.njNibPNp);
        }
        if (i10 == 4) {
            EY5bX.MY3jR mY3jR4 = EY5bX.vo5p9AUA;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            return mY3jR4.eszJ2B0a(layoutInflaterFrom, parent);
        }
        if (i10 == 5) {
            GMtmhHQ.MY3jR mY3jR5 = GMtmhHQ.gmzPK;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            return mY3jR5.eszJ2B0a(layoutInflaterFrom, parent, new AAnYcst());
        }
        if (i10 == 21) {
            AliKj1I.MY3jR mY3jR6 = AliKj1I.gmzPK;
            Intrinsics.checkNotNull(layoutInflaterFrom);
            return mY3jR6.eszJ2B0a(layoutInflaterFrom, parent, new RFQ3AA8());
        }
        switch (i10) {
            case 24:
                AXWzg4r.MY3jR mY3jR7 = AXWzg4r.fdmP9GD;
                Intrinsics.checkNotNull(layoutInflaterFrom);
                return mY3jR7.eszJ2B0a(layoutInflaterFrom, parent, this.njNibPNp);
            case 25:
            case 26:
                ItX6BnZf.MY3jR mY3jR8 = ItX6BnZf.fdmP9GD;
                Intrinsics.checkNotNull(layoutInflaterFrom);
                return mY3jR8.eszJ2B0a(layoutInflaterFrom, parent, this.njNibPNp);
            default:
                net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.AAnYcst aAnYcst2 = net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.njNibPNp;
                Intrinsics.checkNotNull(layoutInflaterFrom);
                return aAnYcst2.eszJ2B0a(layoutInflaterFrom, parent, i10, this.ca3iT);
        }
    }

    public final boolean oyaOvpOs(int i10) {
        U080F u080f = (U080F) CollectionsKt.getOrNull(this.dNE3s, i10);
        if (u080f == null || u080f.zDWsfFRp() != 2) {
            return false;
        }
        return i10 == 0 || ((U080F) this.dNE3s.get(i10 - 1)).zDWsfFRp() != 2;
    }

    public final int q1ORKN() {
        return this.dNE3s.size();
    }

    public final int qLLw0g(int i10, int i11, int i12) {
        try {
            List listSubList = this.xnFvJEz.subList(i11, i12);
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            List list = listSubList;
            if ((list instanceof Collection) && list.isEmpty()) {
                return 0;
            }
            Iterator it2 = list.iterator();
            int i13 = 0;
            while (it2.hasNext()) {
                if (((U080F) it2.next()).zDWsfFRp() == i10 && (i13 = i13 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            return i13;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return 0;
        }
    }

    public final boolean rtsRj(int i10) {
        Iterator it2 = this.dNE3s.iterator();
        int i11 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i11 = -1;
                break;
            }
            if (((U080F) it2.next()).zDWsfFRp() == 0) {
                break;
            }
            i11++;
        }
        return i11 >= 0 && i10 == i11;
    }

    public final boolean sMxPLer(int i10, int i11) {
        if (i11 - this.zigsCJW.size() == 1) {
            return false;
        }
        return this.nhkrxQ.contains(Integer.valueOf(i10));
    }

    public final void uTIfLNK0() {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.xnFvJEz);
            this.xnFvJEz.clear();
            this.xnFvJEz.addAll(this.zigsCJW);
            this.xnFvJEz.addAll(this.dNE3s);
            ArrayList arrayList2 = this.xnFvJEz;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (((U080F) obj).eLbhX59K() instanceof W7Cnq5) {
                    arrayList3.add(obj);
                }
            }
            arrayList3.toString();
            JQAVH.N1vNRFSd n1vNRFSdELbhX59K = JQAVH.eLbhX59K(new TPlO3(arrayList, this.xnFvJEz), true);
            Intrinsics.checkNotNullExpressionValue(n1vNRFSdELbhX59K, "calculateDiff(...)");
            n1vNRFSdELbhX59K.zDWsfFRp(this);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void wtGiK9b(ArrayList list, net.one97.paytm.passbook.uthlisting.ui.viewholder.MY3jR.InterfaceC1792MY3jR interfaceC1792MY3jR) {
        JmXmcSi jmXmcSiELbhX59K;
        Intrinsics.checkNotNullParameter(list, "list");
        this.zigsCJW.clear();
        ArrayList arrayList = this.zigsCJW;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            U080F u080f = (U080F) it2.next();
            int iZDWsfFRp = u080f.zDWsfFRp();
            JmXmcSi jmXmcSiELbhX59K2 = u080f.eLbhX59K();
            Instrument instrument = jmXmcSiELbhX59K2 instanceof Instrument ? (Instrument) jmXmcSiELbhX59K2 : null;
            if (instrument == null || (jmXmcSiELbhX59K = Instrument.copy$default(instrument, null, 0, null, null, null, null, null, null, null, null, null, null, false, false, false, null, 0, 131071, null)) == null) {
                jmXmcSiELbhX59K = u080f.eLbhX59K();
            }
            arrayList2.add(u080f.eszJ2B0a(iZDWsfFRp, jmXmcSiELbhX59K));
        }
        CollectionsKt.addAll(arrayList, arrayList2.toArray(new U080F[0]));
        this.ca3iT = interfaceC1792MY3jR;
        uTIfLNK0();
    }

    public final void zPJpxWz(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.kEFka3 = true;
        try {
            onBindViewHolder(holder, i10);
        } finally {
            this.kEFka3 = false;
        }
    }

    public MY3jR(InterfaceC2132MY3jR uthAdapterListener, boolean z10, boolean z11, boolean z12, String passbookSourceScreen, boolean z13, boolean z14) {
        Intrinsics.checkNotNullParameter(uthAdapterListener, "uthAdapterListener");
        Intrinsics.checkNotNullParameter(passbookSourceScreen, "passbookSourceScreen");
        this.njNibPNp = uthAdapterListener;
        this.vo5p9AUA = z10;
        this.gmzPK = z11;
        this.zYD7SXW6 = z12;
        this.xINpNt2d = passbookSourceScreen;
        this.fdmP9GD = z13;
        this.vskcqLTQ = z14;
        this.dNE3s = new ArrayList();
        this.zigsCJW = new ArrayList();
        this.xnFvJEz = new ArrayList();
        this.cOkM2 = new net.one97.paytm.passbook.customview.MY3jR();
        QLaNltKD qLaNltKDEszJ2B0a = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eLbhX59K().cn2fu()));
        this.sRtu3PUY = qLaNltKDEszJ2B0a;
        this.ytgMq = HUx1xD.eszJ2B0a(qLaNltKDEszJ2B0a);
        this.cOkM2.eszJ2B0a(true);
        this.nhkrxQ = CollectionsKt.listOf((Object[]) new Integer[]{1, 0, 26});
        this.gzG2nSGx = SetsKt.setOf((Object[]) new Integer[]{1, 0, 5, 4, 21, 26});
    }

    /* JADX INFO: renamed from: ni.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2132MY3jR {
        FragmentActivity getContainerActivity();

        void handleDownloadClick(String str);

        void handleOnFilterMetaDataClicked(UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel);

        void handleOnSearchClicked(UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel, String str);

        void handleSpendMoneyRefresh(String str);

        void onMapperItemClicked(String str);

        void onRetryClicked();

        void onShowMoreClicked();

        void refreshUTH(int i10, boolean z10, int i11);

        /* JADX INFO: renamed from: ni.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2133MY3jR {
            public static /* synthetic */ void aXYSYCVY(InterfaceC2132MY3jR interfaceC2132MY3jR, int i10, boolean z10, int i11, int i12, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshUTH");
                }
                if ((i12 & 1) != 0) {
                    i10 = -1;
                }
                if ((i12 & 2) != 0) {
                    z10 = false;
                }
                if ((i12 & 4) != 0) {
                    i11 = 0;
                }
                interfaceC2132MY3jR.refreshUTH(i10, z10, i11);
            }

            public static void eszJ2B0a(InterfaceC2132MY3jR interfaceC2132MY3jR) {
            }
        }
    }
}
