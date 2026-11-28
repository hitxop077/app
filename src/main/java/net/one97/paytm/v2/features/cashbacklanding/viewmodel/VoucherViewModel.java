package net.one97.paytm.v2.features.cashbacklanding.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJRLifafa;
import net.one97.paytm.common.entity.vipcashback.CashbackVoucher;
import net.one97.paytm.common.entity.vipcashback.CashbackVoucherListModal;
import net.one97.paytm.common.entity.vipcashback.CashbackVoucherResponse;
import net.one97.paytm.common.entity.vipcashback.VoucherFilterItem;
import net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8;
import net.one97.paytm.v2.repo.W7Cnq5;
import net.one97.paytm.vipcashback.helper.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0016¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0016¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\bJ%\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00122\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u0004J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R&\u0010*\u001a\u0012\u0012\u0004\u0012\u00020&0\u001aj\b\u0012\u0004\u0012\u00020&`'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R*\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R&\u00107\u001a\u0012\u0012\u0004\u0012\u0002050\u001aj\b\u0012\u0004\u0012\u000205`'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010)R\"\u0010=\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010 R\u0016\u0010?\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00109R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/VoucherViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lzp/MY3jR;", "<init>", "()V", "Landroidx/lifecycle/ZKBAd;", "", "xtDvlagA", "()Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/vipcashback/helper/XbU7b;", "pCNha", "", "ivfTYNl", "offerTag", "", "ajI4U", "(Ljava/lang/String;)V", "kuaYnerb", "", "pos", "", "zDWsfFRp", "(I)Landroidx/lifecycle/ZKBAd;", "g6RGH0", "u4hrVG5i", "status", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", "category", "ueK9oLv", "(ILjava/util/ArrayList;)V", "vY04b", "(I)V", "mdZSo", "Lnet/one97/paytm/common/entity/vipcashback/CashbackVoucherListModal;", "response", "n40GqHTQ", "(Lnet/one97/paytm/common/entity/vipcashback/CashbackVoucherListModal;)V", "Lnet/one97/paytm/v2/features/cashbacklanding/model/RFQ3AA8;", "Lkotlin/collections/ArrayList;", "njNibPNp", "Ljava/util/ArrayList;", "previousList", "vo5p9AUA", "mCategory", "Lnet/one97/paytm/v2/repo/W7Cnq5;", "gmzPK", "Lnet/one97/paytm/v2/repo/W7Cnq5;", "pRC4y", "()Lnet/one97/paytm/v2/repo/W7Cnq5;", "setRepository", "(Lnet/one97/paytm/v2/repo/W7Cnq5;)V", "repository", "Lnet/one97/paytm/common/entity/vipcashback/CashbackVoucher;", "zYD7SXW6", "data", "xINpNt2d", "I", "getMStatus", "()I", "setMStatus", "mStatus", "fdmP9GD", "mPageNumber", "LJp/MY3jR;", "vskcqLTQ", "LJp/MY3jR;", "basicObservable", "pz7TsV", "Z", "isRefresh", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoucherViewModel extends Q5YIo implements p781zp.MY3jR {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public W7Cnq5 repository;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isRefresh;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList mCategory;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ArrayList previousList = new ArrayList();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ArrayList data = new ArrayList();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int mStatus = 1;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int mPageNumber = 1;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Jp.MY3jR basicObservable = new Jp.MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (it2 instanceof XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((XbU7b.RFQ3AA8) it2).eszJ2B0a();
                if (objEszJ2B0a instanceof CashbackVoucherListModal) {
                    VoucherViewModel.this.n40GqHTQ((CashbackVoucherListModal) objEszJ2B0a);
                    return;
                }
                return;
            }
            if (it2 instanceof XbU7b.MY3jR) {
                VoucherViewModel.this.basicObservable.ivfTYNl().setValue(it2);
                return;
            }
            if (it2 instanceof XbU7b.N1vNRFSd) {
                VoucherViewModel.this.basicObservable.ivfTYNl().setValue(it2);
            } else if ((it2 instanceof XbU7b.AAnYcst) && VoucherViewModel.this.previousList.size() == 0) {
                VoucherViewModel.this.basicObservable.ivfTYNl().setValue(it2);
            }
        }
    }

    @Override // p781zp.MY3jR
    public void ajI4U(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        this.isRefresh = true;
        this.mPageNumber = 1;
        ArrayList arrayList = this.previousList;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.basicObservable.eszJ2B0a().setValue(Boolean.FALSE);
        mdZSo();
    }

    @Override // p781zp.MY3jR
    public void g6RGH0(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
    }

    @Override // p781zp.MY3jR
    public ZKBAd ivfTYNl() {
        return this.basicObservable.eLbhX59K();
    }

    @Override // p781zp.MY3jR
    public void kuaYnerb() {
        this.basicObservable.eLbhX59K().setValue(Boolean.TRUE);
        mdZSo();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    public final void mdZSo() {
        String str;
        ZKBAd zKBAdELbhX59K;
        VoucherFilterItem voucherFilterItem;
        ArrayList arrayList = this.mCategory;
        String str2 = "";
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (arrayList.size() > 0) {
                ArrayList arrayList2 = this.mCategory;
                int size = arrayList2 != null ? arrayList2.size() - 1 : -1;
                str = "filter[category]=";
                if (size >= 0) {
                    int i10 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.mCategory;
                        str = str + ((arrayList3 == null || (voucherFilterItem = (VoucherFilterItem) arrayList3.get(i10)) == null) ? null : voucherFilterItem.getId());
                        ArrayList arrayList4 = this.mCategory;
                        if (i10 != (arrayList4 != null ? arrayList4.size() - 1 : -1)) {
                            str = str + ",";
                        }
                        if (i10 == size) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            } else {
                str = "";
            }
        } else {
            str = "";
        }
        String str3 = this.mStatus == 1 ? "&sort=validUpto,asc" : "";
        if (str.length() > 0) {
            str2 = str + "&";
        }
        String str4 = str2 + "filter[status]=" + this.mStatus + str3;
        W7Cnq5 w7Cnq5PRC4y = pRC4y();
        if (w7Cnq5PRC4y == null || (zKBAdELbhX59K = w7Cnq5PRC4y.eLbhX59K(str4, String.valueOf(this.mPageNumber))) == null) {
            return;
        }
        zKBAdELbhX59K.observeForever(new MY3jR());
    }

    public final void n40GqHTQ(CashbackVoucherListModal response) {
        this.mPageNumber++;
        this.basicObservable.eLbhX59K().setValue(Boolean.FALSE);
        CashbackVoucherResponse response2 = response.getResponse();
        ArrayList<CashbackVoucher> voucherList = response2 != null ? response2.getVoucherList() : null;
        if (voucherList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<CashbackVoucher> it2 = voucherList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                CashbackVoucher next = it2.next();
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(null, next.getIcon(), next.getTitle(), next.getSavingsText(), next.getRedemptionType().equals(CJRLifafa.LIFAFA_TYPE_DEAL) ? Zp.RFQ3AA8.MY3jR.eszJ2B0a.zDWsfFRp() : Zp.RFQ3AA8.MY3jR.eszJ2B0a.uTIfLNK0(), false, 32, null);
                String bgImage = next.getBgImage();
                if (bgImage == null) {
                    bgImage = "";
                }
                rfq3aa8.mK94T(bgImage);
                arrayList.add(rfq3aa8);
            }
            if (this.isRefresh) {
                this.data.clear();
                ArrayList arrayList2 = this.previousList;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                this.isRefresh = false;
            }
            if (voucherList.size() > 0) {
                this.data.addAll(voucherList);
            }
            if (arrayList.size() != 0) {
                this.previousList.addAll(arrayList);
                this.basicObservable.ivfTYNl().setValue(new XbU7b.RFQ3AA8(this.previousList));
            } else if (this.previousList.size() == 0) {
                this.basicObservable.ivfTYNl().setValue(new XbU7b.LNd998w());
            }
            AfGFIA afGFIAEszJ2B0a = this.basicObservable.eszJ2B0a();
            String isNext = response.getResponse().getIsNext();
            afGFIAEszJ2B0a.setValue(isNext != null ? Boolean.valueOf(isNext.equals("true")) : null);
        }
    }

    @Override // p781zp.MY3jR
    public ZKBAd pCNha() {
        return this.basicObservable.ivfTYNl();
    }

    public final W7Cnq5 pRC4y() {
        W7Cnq5 w7Cnq5 = this.repository;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    @Override // p781zp.MY3jR
    public ZKBAd u4hrVG5i() {
        return this.basicObservable.eszJ2B0a();
    }

    public final void ueK9oLv(int status, ArrayList category) {
        this.mStatus = status;
        this.mCategory = category;
        this.mPageNumber = 1;
        this.data.clear();
        this.previousList.clear();
        mdZSo();
    }

    public final void vY04b(int status) {
        this.mStatus = status;
        this.mPageNumber = 1;
        this.data.clear();
        this.previousList.clear();
        mdZSo();
    }

    @Override // p781zp.MY3jR
    public ZKBAd xtDvlagA() {
        return null;
    }

    @Override // p781zp.MY3jR
    public ZKBAd zDWsfFRp(int pos) {
        AfGFIA afGFIA = new AfGFIA();
        if (pos >= 0 && pos < this.data.size() && this.data.get(pos) != null) {
            afGFIA.setValue(this.data.get(pos));
        }
        return afGFIA;
    }
}
