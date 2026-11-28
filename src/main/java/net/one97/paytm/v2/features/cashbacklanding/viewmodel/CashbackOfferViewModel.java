package net.one97.paytm.v2.features.cashbacklanding.viewmodel;

import Zp.RFQ3AA8;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.CashbackMergeCardBase;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.v2.features.cashbackoffers.repo.N1vNRFSd;
import net.one97.paytm.v2.features.cashbackoffers.repo.XbU7b;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import p411nc.Jg4Z0Io9;
import p411nc.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\fJ/\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0014j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0015H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u0004J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\u0004R&\u0010)\u001a\u0012\u0012\u0004\u0012\u00020%0$j\b\u0012\u0004\u0012\u00020%`&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010+R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R&\u0010;\u001a\u0012\u0012\u0004\u0012\u0002090$j\b\u0012\u0004\u0012\u000209`&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010(R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER(\u0010N\u001a\b\u0012\u0004\u0012\u00020%0G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR(\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001e0G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010+¨\u0006T"}, d2 = {"Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/CashbackOfferViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lzp/MY3jR;", "<init>", "()V", "Landroidx/lifecycle/ZKBAd;", "", "xtDvlagA", "()Landroidx/lifecycle/ZKBAd;", "extraParameters", "", "vZ7b2", "(Ljava/lang/String;)V", "offerTag", "ajI4U", "Lnet/one97/paytm/vipcashback/helper/XbU7b;", "pCNha", "", "ivfTYNl", "g6RGH0", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "pRC4y", "()Ljava/util/HashMap;", "u4hrVG5i", "kuaYnerb", "", "response", "ueK9oLv", "(Ljava/lang/Object;)V", "", "pos", "zDWsfFRp", "(I)Landroidx/lifecycle/ZKBAd;", "i8UtiT", "vY04b", "Ljava/util/ArrayList;", "Lnet/one97/paytm/v2/features/cashbacklanding/model/RFQ3AA8;", "Lkotlin/collections/ArrayList;", "njNibPNp", "Ljava/util/ArrayList;", "previousList", "vo5p9AUA", "Ljava/lang/String;", "excludedIds", "gmzPK", "beforeTime", "zYD7SXW6", "remainingTypes", "Lnet/one97/paytm/v2/features/cashbackoffers/repo/XbU7b;", "xINpNt2d", "Lnet/one97/paytm/v2/features/cashbackoffers/repo/XbU7b;", "n40GqHTQ", "()Lnet/one97/paytm/v2/features/cashbackoffers/repo/XbU7b;", "setRepository", "(Lnet/one97/paytm/v2/features/cashbackoffers/repo/XbU7b;)V", "repository", "Lnet/one97/paytm/v2/features/cashbacklanding/model/MY3jR;", "fdmP9GD", "data", "LJp/MY3jR;", "vskcqLTQ", "LJp/MY3jR;", "mdZSo", "()LJp/MY3jR;", "setBasicObservable", "(LJp/MY3jR;)V", "basicObservable", "pz7TsV", "Z", "isRefresh", "Landroidx/lifecycle/AfGFIA;", "dNE3s", "Landroidx/lifecycle/AfGFIA;", "wsnPLH", "()Landroidx/lifecycle/AfGFIA;", "setActiveOfferObj", "(Landroidx/lifecycle/AfGFIA;)V", "activeOfferObj", "i2VlO", "q621agW", "setActiveOfferErrorObj", "activeOfferErrorObj", "zigsCJW", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashbackOfferViewModel extends Q5YIo implements p781zp.MY3jR {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String beforeTime;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isRefresh;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String excludedIds;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public XbU7b repository;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String extraParameters;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ArrayList previousList = new ArrayList();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String remainingTypes = "ACTIVE_OFFER,NEW_OFFER";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ArrayList data = new ArrayList();

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Jp.MY3jR basicObservable = new Jp.MY3jR();

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public AfGFIA activeOfferObj = new AfGFIA();

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public AfGFIA activeOfferErrorObj = new AfGFIA();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public AAnYcst() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(net.one97.paytm.vipcashback.helper.XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) it2).eszJ2B0a();
                if (objEszJ2B0a instanceof CashbackMergeCardBase) {
                    CashbackOfferViewModel.this.ueK9oLv(objEszJ2B0a);
                    return;
                }
                return;
            }
            if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                CashbackOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
                return;
            }
            if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                CashbackOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
            } else if ((it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst) && CashbackOfferViewModel.this.previousList.size() == 0) {
                CashbackOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(net.one97.paytm.vipcashback.helper.XbU7b it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) {
                Object objEszJ2B0a = ((net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8) it2).eszJ2B0a();
                if (objEszJ2B0a instanceof CashbackMergeCardBase) {
                    CashbackOfferViewModel.this.ueK9oLv(objEszJ2B0a);
                    return;
                }
                return;
            }
            if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.MY3jR) {
                CashbackOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
                CashbackOfferViewModel.this.getActiveOfferErrorObj().postValue(102);
            } else if (it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.N1vNRFSd) {
                CashbackOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
                CashbackOfferViewModel.this.getActiveOfferErrorObj().postValue(104);
            } else if ((it2 instanceof net.one97.paytm.vipcashback.helper.XbU7b.AAnYcst) && CashbackOfferViewModel.this.previousList.size() == 0) {
                CashbackOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
            }
        }
    }

    @Override // p781zp.MY3jR
    public void ajI4U(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        this.remainingTypes = "ACTIVE_OFFER,NEW_OFFER";
        this.isRefresh = true;
        this.basicObservable.eszJ2B0a().setValue(Boolean.FALSE);
        g6RGH0(offerTag);
    }

    @Override // p781zp.MY3jR
    public void g6RGH0(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        n40GqHTQ().eszJ2B0a(null, null, this.remainingTypes, pRC4y()).observeForever(new MY3jR());
    }

    public final void i8UtiT() {
        this.activeOfferObj = new AfGFIA();
    }

    @Override // p781zp.MY3jR
    public ZKBAd ivfTYNl() {
        return this.basicObservable.eLbhX59K();
    }

    @Override // p781zp.MY3jR
    public void kuaYnerb() {
        this.basicObservable.eLbhX59K().setValue(Boolean.TRUE);
        N1vNRFSd.MY3jR.eszJ2B0a(n40GqHTQ(), this.excludedIds, this.beforeTime, this.remainingTypes, null, 8, null).observeForever(new AAnYcst());
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final Jp.MY3jR getBasicObservable() {
        return this.basicObservable;
    }

    public final XbU7b n40GqHTQ() {
        XbU7b xbU7b = this.repository;
        if (xbU7b != null) {
            return xbU7b;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    @Override // p781zp.MY3jR
    public ZKBAd pCNha() {
        return this.basicObservable.ivfTYNl();
    }

    public final HashMap pRC4y() {
        String str = this.extraParameters;
        String str2 = null;
        if (str != null) {
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extraParameters");
                str = null;
            }
            if (str.length() != 0) {
                try {
                    Gson gsonCreate = new GsonBuilder().create();
                    String str3 = this.extraParameters;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("extraParameters");
                    } else {
                        str2 = str3;
                    }
                    return (HashMap) gsonCreate.fromJson(str2, new TypeToken<HashMap<String, String>>() { // from class: net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel$getMapFromExtraparamater$1
                    }.getType());
                } catch (Exception unused) {
                    return new HashMap();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final AfGFIA getActiveOfferErrorObj() {
        return this.activeOfferErrorObj;
    }

    @Override // p781zp.MY3jR
    public ZKBAd u4hrVG5i() {
        return this.basicObservable.eszJ2B0a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:115:0x01af A[PHI: r8 r12 r13 r14 r15
  0x01af: PHI (r8v5 int) = (r8v4 int), (r8v4 int), (r8v27 int), (r8v27 int) binds: [B:179:0x028e, B:181:0x0294, B:112:0x01a7, B:114:0x01ad] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r12v5 java.lang.String) = (r12v3 java.lang.String), (r12v3 java.lang.String), (r12v26 java.lang.String), (r12v26 java.lang.String) binds: [B:179:0x028e, B:181:0x0294, B:112:0x01a7, B:114:0x01ad] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r13v5 java.lang.String) = (r13v3 java.lang.String), (r13v3 java.lang.String), (r13v21 java.lang.String), (r13v21 java.lang.String) binds: [B:179:0x028e, B:181:0x0294, B:112:0x01a7, B:114:0x01ad] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r14v5 java.lang.String) = (r14v3 java.lang.String), (r14v3 java.lang.String), (r14v16 java.lang.String), (r14v16 java.lang.String) binds: [B:179:0x028e, B:181:0x0294, B:112:0x01a7, B:114:0x01ad] A[DONT_GENERATE, DONT_INLINE]
  0x01af: PHI (r15v6 boolean) = (r15v3 boolean), (r15v3 boolean), (r15v15 boolean), (r15v15 boolean) binds: [B:179:0x028e, B:181:0x0294, B:112:0x01a7, B:114:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:157:0x024b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0257  */
    /* JADX WARN: Code duplicated, block: B:161:0x025d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0264  */
    /* JADX WARN: Code duplicated, block: B:166:0x026a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0271  */
    /* JADX WARN: Code duplicated, block: B:171:0x0277  */
    /* JADX WARN: Code duplicated, block: B:174:0x027e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0289  */
    /* JADX WARN: Code duplicated, block: B:180:0x0290  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0130 A[PHI: r8 r12 r13
  0x0130: PHI (r8v32 int) = (r8v22 int), (r8v22 int), (r8v37 int), (r8v37 int), (r8v37 int), (r8v37 int) binds: [B:131:0x01ef, B:133:0x01fd, B:72:0x0114, B:74:0x011a, B:76:0x0120, B:78:0x012e] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r12v29 java.lang.String) = 
  (r12v20 java.lang.String)
  (r12v20 java.lang.String)
  (r12v34 java.lang.String)
  (r12v34 java.lang.String)
  (r12v34 java.lang.String)
  (r12v34 java.lang.String)
 binds: [B:131:0x01ef, B:133:0x01fd, B:72:0x0114, B:74:0x011a, B:76:0x0120, B:78:0x012e] A[DONT_GENERATE, DONT_INLINE]
  0x0130: PHI (r13v23 java.lang.String) = 
  (r13v17 java.lang.String)
  (r13v17 java.lang.String)
  (r13v28 java.lang.String)
  (r13v28 java.lang.String)
  (r13v28 java.lang.String)
  (r13v28 java.lang.String)
 binds: [B:131:0x01ef, B:133:0x01fd, B:72:0x0114, B:74:0x011a, B:76:0x0120, B:78:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x0164  */
    /* JADX WARN: Failed to find 'out' block for switch in B:52:0x00d7. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void ueK9oLv(Object response) {
        boolean z10;
        int iZPJpxWz;
        ScratchCard unscratchedCardData;
        String id2;
        ScratchCard unscratchedCardData2;
        String expireAt;
        ScratchCard unscratchedCardData3;
        String expiryText;
        ScratchCard unscratchedCardData4;
        boolean zBooleanValue;
        ScratchCard unscratchedCardData5;
        String redemptionMaxAmount;
        Boolean luckyDraw;
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        NUIvmoc info;
        p411nc.MY3jR campaign;
        String campaignDetailDeeplink;
        String redemptionMaxAmount2;
        Boolean luckyDraw2;
        int iDUI84;
        String strValueOf;
        String newOffersImageUrl;
        String string;
        Boolean luckyDraw3;
        NUIvmoc info2;
        p411nc.MY3jR campaign2;
        NUIvmoc info3;
        p411nc.MY3jR campaign3;
        ArrayList<String> remainingTypes;
        ArrayList<Long> excludedIds;
        this.basicObservable.eLbhX59K().setValue(Boolean.FALSE);
        if (response instanceof CashbackMergeCardBase) {
            CashbackMergeCardBase cashbackMergeCardBase = (CashbackMergeCardBase) response;
            net.one97.paytm.v2.features.cashbacklanding.model.AAnYcst data = cashbackMergeCardBase.getData();
            ArrayList<net.one97.paytm.v2.features.cashbacklanding.model.MY3jR> cardOfferDataList = data != null ? data.getCardOfferDataList() : null;
            net.one97.paytm.v2.features.cashbacklanding.model.AAnYcst data2 = cashbackMergeCardBase.getData();
            if ((data2 != null ? data2.getExcludedIds() : null) == null) {
                this.excludedIds = null;
            } else {
                net.one97.paytm.v2.features.cashbacklanding.model.AAnYcst data3 = cashbackMergeCardBase.getData();
                if (((data3 == null || (excludedIds = data3.getExcludedIds()) == null) ? 0 : excludedIds.size()) > 0) {
                    net.one97.paytm.v2.features.cashbacklanding.model.AAnYcst data4 = cashbackMergeCardBase.getData();
                    Intrinsics.checkNotNull(data4);
                    ArrayList<Long> excludedIds2 = data4.getExcludedIds();
                    Intrinsics.checkNotNull(excludedIds2);
                    this.excludedIds = TextUtils.join(",", excludedIds2);
                } else {
                    this.excludedIds = null;
                }
            }
            net.one97.paytm.v2.features.cashbacklanding.model.AAnYcst data5 = cashbackMergeCardBase.getData();
            this.beforeTime = data5 != null ? data5.getBeforeTime() : null;
            net.one97.paytm.v2.features.cashbacklanding.model.AAnYcst data6 = cashbackMergeCardBase.getData();
            if ((data6 != null ? data6.getRemainingTypes() : null) == null) {
                this.remainingTypes = null;
            } else {
                net.one97.paytm.v2.features.cashbacklanding.model.AAnYcst data7 = cashbackMergeCardBase.getData();
                if (((data7 == null || (remainingTypes = data7.getRemainingTypes()) == null) ? 0 : remainingTypes.size()) > 0) {
                    net.one97.paytm.v2.features.cashbacklanding.model.AAnYcst data8 = cashbackMergeCardBase.getData();
                    ArrayList<String> remainingTypes2 = data8 != null ? data8.getRemainingTypes() : null;
                    Intrinsics.checkNotNull(remainingTypes2);
                    this.remainingTypes = TextUtils.join(",", remainingTypes2);
                } else {
                    this.remainingTypes = null;
                }
            }
            if (cardOfferDataList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<net.one97.paytm.v2.features.cashbacklanding.model.MY3jR> it2 = cardOfferDataList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    net.one97.paytm.v2.features.cashbacklanding.model.MY3jR next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    net.one97.paytm.v2.features.cashbacklanding.model.MY3jR mY3jR = next;
                    String cardType = mY3jR.getCardType();
                    String str5 = "";
                    if (cardType != null) {
                        switch (cardType.hashCode()) {
                            case -1897800923:
                                if (cardType.equals("LOCKED_CARD")) {
                                    int iIvfTYNl = RFQ3AA8.MY3jR.eszJ2B0a.ivfTYNl();
                                    ScratchCard lockedCardData = mY3jR.getLockedCardData();
                                    if (lockedCardData == null || (id2 = lockedCardData.getId()) == null) {
                                        id2 = "";
                                    }
                                    ScratchCard lockedCardData2 = mY3jR.getLockedCardData();
                                    zBooleanValue = (lockedCardData2 == null || (luckyDraw2 = lockedCardData2.getLuckyDraw()) == null) ? false : luckyDraw2.booleanValue();
                                    ScratchCard lockedCardData3 = mY3jR.getLockedCardData();
                                    redemptionMaxAmount = (lockedCardData3 == null || (redemptionMaxAmount2 = lockedCardData3.getRedemptionMaxAmount()) == null) ? "" : redemptionMaxAmount2;
                                    i10 = iIvfTYNl;
                                    str2 = "";
                                    expireAt = str2;
                                    expiryText = expireAt;
                                    str = expiryText;
                                } else {
                                    iZPJpxWz = RFQ3AA8.MY3jR.eszJ2B0a.zPJpxWz();
                                    unscratchedCardData = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData != null || (id2 = unscratchedCardData.getId()) == null) {
                                        id2 = "";
                                    }
                                    unscratchedCardData2 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData2 != null || (expireAt = unscratchedCardData2.getExpireAt()) == null) {
                                        expireAt = "";
                                    }
                                    unscratchedCardData3 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData3 != null || (expiryText = unscratchedCardData3.getExpiryText()) == null) {
                                        expiryText = "";
                                    }
                                    unscratchedCardData4 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData4 != null || (luckyDraw = unscratchedCardData4.getLuckyDraw()) == null) {
                                        zBooleanValue = false;
                                    } else {
                                        zBooleanValue = luckyDraw.booleanValue();
                                    }
                                    unscratchedCardData5 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData5 != null || (redemptionMaxAmount = unscratchedCardData5.getRedemptionMaxAmount()) == null) {
                                        redemptionMaxAmount = "";
                                    }
                                    i10 = iZPJpxWz;
                                    str2 = "";
                                    str = str2;
                                }
                                str3 = id2;
                                str4 = redemptionMaxAmount;
                                break;
                            case -849374531:
                                if (cardType.equals("NEW_OFFER")) {
                                    iDUI84 = RFQ3AA8.MY3jR.eszJ2B0a.dUI84();
                                    p411nc.MY3jR newOfferData = mY3jR.getNewOfferData();
                                    strValueOf = String.valueOf(newOfferData != null ? Integer.valueOf(newOfferData.getId()) : null);
                                    p411nc.MY3jR newOfferData2 = mY3jR.getNewOfferData();
                                    if (newOfferData2 == null || (newOffersImageUrl = newOfferData2.getNewOffersImageUrl()) == null) {
                                        newOffersImageUrl = "";
                                    }
                                    p411nc.MY3jR newOfferData3 = mY3jR.getNewOfferData();
                                    if (newOfferData3 == null || (string = Integer.valueOf(newOfferData3.getId()).toString()) == null) {
                                        string = "";
                                    }
                                    zBooleanValue = false;
                                    i10 = iDUI84;
                                    str3 = strValueOf;
                                    str = newOffersImageUrl;
                                    str2 = string;
                                    str4 = "";
                                    expireAt = str4;
                                    expiryText = expireAt;
                                }
                                iZPJpxWz = RFQ3AA8.MY3jR.eszJ2B0a.zPJpxWz();
                                unscratchedCardData = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData != null) {
                                    id2 = "";
                                } else {
                                    id2 = "";
                                }
                                unscratchedCardData2 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData2 != null) {
                                    expireAt = "";
                                } else {
                                    expireAt = "";
                                }
                                unscratchedCardData3 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData3 != null) {
                                    expiryText = "";
                                } else {
                                    expiryText = "";
                                }
                                unscratchedCardData4 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData4 != null) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = false;
                                }
                                unscratchedCardData5 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData5 != null) {
                                    redemptionMaxAmount = "";
                                } else {
                                    redemptionMaxAmount = "";
                                }
                                i10 = iZPJpxWz;
                                str2 = "";
                                str = str2;
                                str3 = id2;
                                str4 = redemptionMaxAmount;
                                break;
                            case 456978799:
                                if (cardType.equals("UNSCRATCHED_CARD")) {
                                    if (mY3jR.getUnscratchedCardData() != null) {
                                        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                                        ScratchCard unscratchedCardData6 = mY3jR.getUnscratchedCardData();
                                        Intrinsics.checkNotNull(unscratchedCardData6);
                                        if (companion.ax4dV(unscratchedCardData6)) {
                                            iZPJpxWz = RFQ3AA8.MY3jR.eszJ2B0a.zPJpxWz();
                                        } else {
                                            iZPJpxWz = RFQ3AA8.MY3jR.eszJ2B0a.qLLw0g();
                                        }
                                    } else {
                                        iZPJpxWz = RFQ3AA8.MY3jR.eszJ2B0a.qLLw0g();
                                    }
                                    ScratchCard unscratchedCardData7 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData7 == null || (id2 = unscratchedCardData7.getId()) == null) {
                                        id2 = "";
                                    }
                                    ScratchCard unscratchedCardData8 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData8 == null || (expireAt = unscratchedCardData8.getExpireAt()) == null) {
                                        expireAt = "";
                                    }
                                    ScratchCard unscratchedCardData9 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData9 == null || (expiryText = unscratchedCardData9.getExpiryText()) == null) {
                                        expiryText = "";
                                    }
                                    ScratchCard unscratchedCardData10 = mY3jR.getUnscratchedCardData();
                                    zBooleanValue = (unscratchedCardData10 == null || (luckyDraw3 = unscratchedCardData10.getLuckyDraw()) == null) ? false : luckyDraw3.booleanValue();
                                    ScratchCard unscratchedCardData11 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData11 == null || (redemptionMaxAmount = unscratchedCardData11.getRedemptionMaxAmount()) == null) {
                                        redemptionMaxAmount = "";
                                    }
                                } else {
                                    iZPJpxWz = RFQ3AA8.MY3jR.eszJ2B0a.zPJpxWz();
                                    unscratchedCardData = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData != null) {
                                        id2 = "";
                                    } else {
                                        id2 = "";
                                    }
                                    unscratchedCardData2 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData2 != null) {
                                        expireAt = "";
                                    } else {
                                        expireAt = "";
                                    }
                                    unscratchedCardData3 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData3 != null) {
                                        expiryText = "";
                                    } else {
                                        expiryText = "";
                                    }
                                    unscratchedCardData4 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData4 != null) {
                                        zBooleanValue = false;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    unscratchedCardData5 = mY3jR.getUnscratchedCardData();
                                    if (unscratchedCardData5 != null) {
                                        redemptionMaxAmount = "";
                                    } else {
                                        redemptionMaxAmount = "";
                                    }
                                }
                                i10 = iZPJpxWz;
                                str2 = "";
                                str = str2;
                                str3 = id2;
                                str4 = redemptionMaxAmount;
                                break;
                            case 702290883:
                                if (cardType.equals("ACTIVE_OFFER")) {
                                    iDUI84 = RFQ3AA8.MY3jR.eszJ2B0a.eszJ2B0a();
                                    Jg4Z0Io9 activeOfferData = mY3jR.getActiveOfferData();
                                    if (activeOfferData == null || (strValueOf = activeOfferData.getId()) == null) {
                                        strValueOf = "";
                                    }
                                    Jg4Z0Io9 activeOfferData2 = mY3jR.getActiveOfferData();
                                    if (activeOfferData2 == null || (info3 = activeOfferData2.getInfo()) == null || (campaign3 = info3.getCampaign()) == null || (newOffersImageUrl = campaign3.getNewOffersImageUrl()) == null) {
                                        newOffersImageUrl = "";
                                    }
                                    Jg4Z0Io9 activeOfferData3 = mY3jR.getActiveOfferData();
                                    if (activeOfferData3 == null || (info2 = activeOfferData3.getInfo()) == null || (campaign2 = info2.getCampaign()) == null || (string = Integer.valueOf(campaign2.getId()).toString()) == null) {
                                        string = "";
                                    }
                                    zBooleanValue = false;
                                    i10 = iDUI84;
                                    str3 = strValueOf;
                                    str = newOffersImageUrl;
                                    str2 = string;
                                    str4 = "";
                                    expireAt = str4;
                                    expiryText = expireAt;
                                }
                                iZPJpxWz = RFQ3AA8.MY3jR.eszJ2B0a.zPJpxWz();
                                unscratchedCardData = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData != null) {
                                    id2 = "";
                                } else {
                                    id2 = "";
                                }
                                unscratchedCardData2 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData2 != null) {
                                    expireAt = "";
                                } else {
                                    expireAt = "";
                                }
                                unscratchedCardData3 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData3 != null) {
                                    expiryText = "";
                                } else {
                                    expiryText = "";
                                }
                                unscratchedCardData4 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData4 != null) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = false;
                                }
                                unscratchedCardData5 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData5 != null) {
                                    redemptionMaxAmount = "";
                                } else {
                                    redemptionMaxAmount = "";
                                }
                                i10 = iZPJpxWz;
                                str2 = "";
                                str = str2;
                                str3 = id2;
                                str4 = redemptionMaxAmount;
                                break;
                            default:
                                iZPJpxWz = RFQ3AA8.MY3jR.eszJ2B0a.zPJpxWz();
                                unscratchedCardData = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData != null) {
                                    id2 = "";
                                } else {
                                    id2 = "";
                                }
                                unscratchedCardData2 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData2 != null) {
                                    expireAt = "";
                                } else {
                                    expireAt = "";
                                }
                                unscratchedCardData3 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData3 != null) {
                                    expiryText = "";
                                } else {
                                    expiryText = "";
                                }
                                unscratchedCardData4 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData4 != null) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = false;
                                }
                                unscratchedCardData5 = mY3jR.getUnscratchedCardData();
                                if (unscratchedCardData5 != null) {
                                    redemptionMaxAmount = "";
                                } else {
                                    redemptionMaxAmount = "";
                                }
                                i10 = iZPJpxWz;
                                str2 = "";
                                str = str2;
                                str3 = id2;
                                str4 = redemptionMaxAmount;
                                break;
                        }
                    } else {
                        iZPJpxWz = RFQ3AA8.MY3jR.eszJ2B0a.zPJpxWz();
                        unscratchedCardData = mY3jR.getUnscratchedCardData();
                        if (unscratchedCardData != null) {
                            id2 = "";
                        } else {
                            id2 = "";
                        }
                        unscratchedCardData2 = mY3jR.getUnscratchedCardData();
                        if (unscratchedCardData2 != null) {
                            expireAt = "";
                        } else {
                            expireAt = "";
                        }
                        unscratchedCardData3 = mY3jR.getUnscratchedCardData();
                        if (unscratchedCardData3 != null) {
                            expiryText = "";
                        } else {
                            expiryText = "";
                        }
                        unscratchedCardData4 = mY3jR.getUnscratchedCardData();
                        if (unscratchedCardData4 != null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = false;
                        }
                        unscratchedCardData5 = mY3jR.getUnscratchedCardData();
                        if (unscratchedCardData5 != null) {
                            redemptionMaxAmount = "";
                        } else {
                            redemptionMaxAmount = "";
                        }
                        i10 = iZPJpxWz;
                        str2 = "";
                        str = str2;
                        str3 = id2;
                        str4 = redemptionMaxAmount;
                    }
                    net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(str3, str, null, mY3jR.getMessage(), null, i10, false, 64, null);
                    rfq3aa8.egsKh(expireAt);
                    rfq3aa8.ceTXybVl(expiryText);
                    rfq3aa8.aNB31q(zBooleanValue);
                    rfq3aa8.m7KrVcu(str4);
                    rfq3aa8.wZvYQ(mY3jR.getUnscratchedCardData());
                    rfq3aa8.eTQUrp(str2);
                    Jg4Z0Io9 activeOfferData4 = mY3jR.getActiveOfferData();
                    if (activeOfferData4 != null && (info = activeOfferData4.getInfo()) != null && (campaign = info.getCampaign()) != null && (campaignDetailDeeplink = campaign.getCampaignDetailDeeplink()) != null) {
                        str5 = campaignDetailDeeplink;
                    }
                    rfq3aa8.akPTh9t(str5);
                    String cardType2 = mY3jR.getCardType();
                    if (Intrinsics.areEqual(cardType2, "ACTIVE_OFFER")) {
                        rfq3aa8.nyeBEo(mY3jR);
                    } else if (Intrinsics.areEqual(cardType2, "NEW_OFFER")) {
                        rfq3aa8.nyeBEo(mY3jR);
                    }
                    arrayList.add(rfq3aa8);
                }
                z10 = true;
                if (arrayList.size() > 0) {
                    this.activeOfferObj.postValue(arrayList.get(0));
                } else {
                    this.activeOfferObj.postValue(new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(null, null, null, null, 0, false, 63, null));
                }
                if (this.isRefresh) {
                    this.data.clear();
                    ArrayList arrayList2 = this.previousList;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    this.isRefresh = false;
                }
                if (arrayList.size() != 0 && cardOfferDataList.size() > 0) {
                    int size = cardOfferDataList.size() - 1;
                    if (size >= 0) {
                        int i11 = 0;
                        while (true) {
                            if (!this.data.contains(cardOfferDataList.get(i11))) {
                                this.data.add(cardOfferDataList.get(i11));
                                this.previousList.add(arrayList.get(i11));
                            }
                            if (i11 != size) {
                                i11++;
                            }
                        }
                    }
                    this.basicObservable.ivfTYNl().setValue(new net.one97.paytm.vipcashback.helper.XbU7b.RFQ3AA8(this.previousList));
                } else if (this.previousList.size() == 0) {
                    this.basicObservable.ivfTYNl().setValue(new net.one97.paytm.vipcashback.helper.XbU7b.LNd998w());
                }
            } else {
                z10 = true;
            }
            AfGFIA afGFIAEszJ2B0a = this.basicObservable.eszJ2B0a();
            String str6 = this.remainingTypes;
            afGFIAEszJ2B0a.setValue(str6 != null ? Boolean.valueOf(!(str6.length() == 0 ? z10 : false)) : Boolean.FALSE);
        }
    }

    public final void vY04b() {
        this.activeOfferErrorObj = new AfGFIA();
    }

    public final void vZ7b2(String extraParameters) {
        Intrinsics.checkNotNullParameter(extraParameters, "extraParameters");
        this.extraParameters = extraParameters;
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final AfGFIA getActiveOfferObj() {
        return this.activeOfferObj;
    }

    @Override // p781zp.MY3jR
    public ZKBAd xtDvlagA() {
        return null;
    }

    @Override // p781zp.MY3jR
    public ZKBAd zDWsfFRp(int pos) {
        AfGFIA afGFIA = new AfGFIA();
        if (pos >= 0 && pos < this.data.size()) {
            afGFIA.setValue(this.data.get(pos));
        }
        return afGFIA;
    }
}
