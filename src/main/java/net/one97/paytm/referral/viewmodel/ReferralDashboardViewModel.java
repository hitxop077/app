package net.one97.paytm.referral.viewmodel;

import android.text.SpannableString;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.referral.model.Bv3FS;
import net.one97.paytm.referral.model.Gyx10a;
import net.one97.paytm.referral.model.VI3TfJlk;
import net.one97.paytm.referral.model.W7Cnq5;
import net.one97.paytm.referral.model.XR9Xco;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0012J7\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00150&j\b\u0012\u0004\u0012\u00020\u0015`'2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020 0&j\b\u0012\u0004\u0012\u00020 `'H\u0002¢\u0006\u0004\b)\u0010*JK\u0010/\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0\t2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020 0&j\b\u0012\u0004\u0012\u00020 `'2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b/\u00100J/\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020,2\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020 0&j\b\u0012\u0004\u0012\u00020 `'H\u0002¢\u0006\u0004\b2\u00103J'\u00106\u001a\u00020\u00062\u0006\u00104\u001a\u00020-2\u0006\u00105\u001a\u00020-2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b8\u0010#J\u0019\u0010:\u001a\u00020\u00152\b\u00109\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b:\u0010;J1\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020-\u0018\u00010>2\b\u0010<\u001a\u0004\u0018\u00010\u00152\b\u0010=\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bA\u0010#J%\u0010D\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00152\u0006\u0010C\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bD\u0010EJ%\u0010F\u001a\u00020\u00062\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020 0&j\b\u0012\u0004\u0012\u00020 `'¢\u0006\u0004\bF\u0010GJ%\u0010J\u001a\u0012\u0012\u0004\u0012\u00020I0&j\b\u0012\u0004\u0012\u00020I`'2\u0006\u0010H\u001a\u00020\u0015¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020\u0015¢\u0006\u0004\bM\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010\u0005R\"\u0010$\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR:\u0010a\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00150Z0Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010p\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010t\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010k\u001a\u0004\br\u0010m\"\u0004\bs\u0010oR$\u0010{\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010\u007f\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010v\u001a\u0004\b}\u0010x\"\u0004\b~\u0010zR8\u0010\u0085\u0001\u001a\u0012\u0012\u0004\u0012\u00020I0&j\b\u0012\u0004\u0012\u00020I`'8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0005\b\u0084\u0001\u0010G¨\u0006\u0086\u0001"}, d2 = {"Lnet/one97/paytm/referral/viewmodel/ReferralDashboardViewModel;", "Lnet/one97/paytm/referral/viewmodel/ContactReferralViewModel;", "Lwm/LNd998w;", "repository", "<init>", "(Lwm/LNd998w;)V", "", "xAtQNfA", "()V", "Lxm/MY3jR;", "Lnet/one97/paytm/referral/model/Gyx10a;", "result", "Lnet/one97/paytm/referral/model/XR9Xco;", "referralStatus", "nimiGA", "(Lxm/MY3jR;Lnet/one97/paytm/referral/model/XR9Xco;)V", "resultData", "pdXyh7Bq", "(Lnet/one97/paytm/referral/model/Gyx10a;Lnet/one97/paytm/referral/model/XR9Xco;)V", "Lnet/one97/paytm/referral/model/VI3TfJlk;", TooltipItemAddressModel.TYPE_ITEM, "", "status", "fgJ48", "(Lnet/one97/paytm/referral/model/VI3TfJlk;Ljava/lang/String;)V", "iAHTCl", "(Lnet/one97/paytm/referral/model/VI3TfJlk;)V", "reward", "", "sTQ00MK", "(Ljava/lang/String;)Z", "ldrPnFf5", "Lnet/one97/paytm/referral/model/SFMiYa;", "referee", "z4RQA", "(Lnet/one97/paytm/referral/model/SFMiYa;)V", "refereeListData", "c7h0nDNJ", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "referees", "rq4qoQ", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", "Lcom/paytm/contactsSdk/models/ContactModel;", "", "size", "kbvYIwF", "(Lxm/MY3jR;Ljava/util/ArrayList;ILjava/lang/String;)V", SFMiYa.CONTACT_MSG, "pVONR3", "(Lcom/paytm/contactsSdk/models/ContactModel;Ljava/util/ArrayList;)V", "apiStatus", "listSize", "gmzPK", "(IILjava/lang/String;)V", "nDrscDv", "updatedAt", "csdTuPIG", "(Ljava/lang/String;)Ljava/lang/String;", "cta", "ctaQuestion", "Lkotlin/Pair;", "gW1Jxr", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", "quq9gmL", "userId", "rcg", "d1Kf5", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/referral/model/XR9Xco;)V", "vo5p9AUA", "(Ljava/util/ArrayList;)V", "response", "Lnet/one97/paytm/referral/model/W7Cnq5;", "hob1ko", "(Ljava/lang/String;)Ljava/util/ArrayList;", "mobileNo", "hE6Cgm", "iKLSkMU1", "Lwm/LNd998w;", "getRepository", "()Lwm/LNd998w;", "setRepository", "pl7gz", "Lnet/one97/paytm/referral/model/Gyx10a;", "ioVdxLDA", "()Lnet/one97/paytm/referral/model/Gyx10a;", "setRefereeListData", "(Lnet/one97/paytm/referral/model/Gyx10a;)V", "Landroidx/lifecycle/AfGFIA;", "Lkotlin/Triple;", "dUMDR3", "Landroidx/lifecycle/AfGFIA;", "dqdxF", "()Landroidx/lifecycle/AfGFIA;", "setRefereeListUpdated", "(Landroidx/lifecycle/AfGFIA;)V", "refereeListUpdated", "Lcom/paytm/network/model/NetworkCustomError;", "utI2b6", "Lcom/paytm/network/model/NetworkCustomError;", "getNetworkCustomError", "()Lcom/paytm/network/model/NetworkCustomError;", "setNetworkCustomError", "(Lcom/paytm/network/model/NetworkCustomError;)V", "networkCustomError", "qIFPdAS", "Z", "jZtQfzH", "()Z", "setHasNext", "(Z)V", "hasNext", "rIHX3", "w3z30k", "njNibPNp", "isLoading", "rVVCuD", "Ljava/lang/String;", "getExcludeIds", "()Ljava/lang/String;", "setExcludeIds", "(Ljava/lang/String;)V", "excludeIds", "jG3Kcwxd", "getBeforeId", "setBeforeId", "beforeId", "pLwVUFgf", "Ljava/util/ArrayList;", "getContactList", "()Ljava/util/ArrayList;", "setContactList", "contactList", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReferralDashboardViewModel extends ContactReferralViewModel {

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public AfGFIA refereeListUpdated;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public p691wm.LNd998w repository;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public String beforeId;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public ArrayList contactList;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public Gyx10a refereeListData;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public boolean hasNext;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public boolean isLoading;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public String excludeIds;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public NetworkCustomError networkCustomError;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p720xm.AAnYcst.values().length];
            try {
                iArr[p720xm.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p720xm.AAnYcst.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReferralDashboardViewModel(p691wm.LNd998w repository) {
        super(repository);
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.refereeListData = new Gyx10a();
        this.refereeListUpdated = new AfGFIA();
        this.networkCustomError = new NetworkCustomError();
        this.excludeIds = "";
        this.beforeId = "";
        this.contactList = new ArrayList();
    }

    public static final void fRUMnd(ReferralDashboardViewModel referralDashboardViewModel, ArrayList arrayList, int i10, XR9Xco xR9Xco, p720xm.MY3jR mY3jR) {
        Intrinsics.checkNotNull(mY3jR);
        String status = xR9Xco.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        referralDashboardViewModel.kbvYIwF(mY3jR, arrayList, i10, status);
    }

    public static final Unit wAaBOFLE(ReferralDashboardViewModel referralDashboardViewModel, XR9Xco xR9Xco, p720xm.MY3jR mY3jR) {
        if (mY3jR != null) {
            referralDashboardViewModel.nimiGA(mY3jR, xR9Xco);
        }
        return Unit.INSTANCE;
    }

    public final void c7h0nDNJ(Gyx10a refereeListData, final XR9Xco referralStatus) {
        VI3TfJlk data = refereeListData.getData();
        final ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals = data != null ? data.getReferrals() : null;
        if (referrals != null && !referrals.isEmpty()) {
            final int size = referrals.size();
            this.repository.eszJ2B0a(rq4qoQ(referrals)).observeForever(new RNKsLmd() { // from class: net.one97.paytm.referral.viewmodel.RFQ3AA8
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    ReferralDashboardViewModel.fRUMnd(this.njNibPNp, referrals, size, referralStatus, (p720xm.MY3jR) obj);
                }
            });
        } else {
            String status = referralStatus.getStatus();
            Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
            gmzPK(0, 0, status);
        }
    }

    public final String csdTuPIG(String updatedAt) {
        try {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            if (updatedAt == null) {
                updatedAt = "";
            }
            return companion.fk0tr(Long.parseLong(updatedAt), "dd MMM ''yy");
        } catch (Exception unused) {
            return "";
        }
    }

    public final void d1Kf5(String userId, String rcg, final XR9Xco referralStatus) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(rcg, "rcg");
        Intrinsics.checkNotNullParameter(referralStatus, "referralStatus");
        xAtQNfA();
        p691wm.LNd998w lNd998w = this.repository;
        String status = referralStatus.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        String str = this.excludeIds;
        String str2 = str == null ? "" : str;
        String str3 = this.beforeId;
        lNd998w.zDWsfFRp(userId, rcg, status, str2, str3 == null ? "" : str3).observeForever(new AAnYcst(new Function1() { // from class: net.one97.paytm.referral.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReferralDashboardViewModel.wAaBOFLE(this.njNibPNp, referralStatus, (p720xm.MY3jR) obj);
            }
        }));
    }

    /* JADX INFO: renamed from: dqdxF, reason: from getter */
    public final AfGFIA getRefereeListUpdated() {
        return this.refereeListUpdated;
    }

    public final void fgJ48(VI3TfJlk item, String status) {
        if (StringsKt.equals(status, "completed", true)) {
            iAHTCl(item);
        }
        if (StringsKt.equals(status, "active", true)) {
            ldrPnFf5(item);
        }
    }

    public final Pair gW1Jxr(String cta, String ctaQuestion) {
        if ((cta == null || StringsKt.isBlank(cta)) && (ctaQuestion == null || StringsKt.isBlank(ctaQuestion))) {
            return null;
        }
        if (cta == null || StringsKt.isBlank(cta)) {
            if (ctaQuestion == null) {
                ctaQuestion = "";
            }
            return TuplesKt.to(ctaQuestion, 0);
        }
        if (ctaQuestion == null || StringsKt.isBlank(ctaQuestion)) {
            return TuplesKt.to(cta, 0);
        }
        return TuplesKt.to(ctaQuestion + " " + cta, Integer.valueOf(ctaQuestion.length()));
    }

    public final void gmzPK(int apiStatus, int listSize, String status) {
        this.refereeListUpdated.postValue(new Triple(Integer.valueOf(apiStatus), Integer.valueOf(listSize), status));
        this.isLoading = false;
    }

    public final boolean hE6Cgm(String mobileNo) {
        Intrinsics.checkNotNullParameter(mobileNo, "mobileNo");
        try {
            Long.parseLong(mobileNo);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final ArrayList hob1ko(String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.length() == 0) {
            return this.contactList;
        }
        if (!this.contactList.isEmpty()) {
            return this.contactList;
        }
        try {
            ArrayList arrayList = (ArrayList) new Gson().fromJson(response, new TypeToken<List<? extends W7Cnq5>>() { // from class: net.one97.paytm.referral.viewmodel.ReferralDashboardViewModel$getContactListFromString$1
            }.getType());
            this.contactList = arrayList;
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public final void iAHTCl(VI3TfJlk item) {
        ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals = item.getReferrals();
        if (referrals == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : referrals) {
            if (sTQ00MK(((net.one97.paytm.referral.model.SFMiYa) obj).getReferralReward())) {
                arrayList.add(obj);
            }
        }
        referrals.clear();
        referrals.addAll(arrayList);
    }

    /* JADX INFO: renamed from: ioVdxLDA, reason: from getter */
    public final Gyx10a getRefereeListData() {
        return this.refereeListData;
    }

    /* JADX INFO: renamed from: jZtQfzH, reason: from getter */
    public final boolean getHasNext() {
        return this.hasNext;
    }

    public final void kbvYIwF(p720xm.MY3jR result, ArrayList referees, int size, String status) {
        List list;
        if (result.zDWsfFRp() == p720xm.AAnYcst.SUCCESS && (list = (List) result.eszJ2B0a()) != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                pVONR3((ContactModel) it2.next(), referees);
            }
        }
        vo5p9AUA(referees);
        gmzPK(1, size, status);
    }

    public final void ldrPnFf5(VI3TfJlk item) {
        net.one97.paytm.referral.model.SFMiYa sFMiYa;
        ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals = item.getReferrals();
        if (referrals == null) {
            return;
        }
        for (net.one97.paytm.referral.model.SFMiYa sFMiYa2 : referrals) {
            if (sFMiYa2 != null) {
                z4RQA(sFMiYa2);
            }
        }
        if (referrals.isEmpty() || referrals.size() >= 5 || (sFMiYa = referrals.get(0)) == null) {
            return;
        }
        sFMiYa.setCollectibleListShown(Boolean.TRUE);
    }

    public final void nDrscDv(net.one97.paytm.referral.model.SFMiYa referee) {
        referee.setFormattedDate(csdTuPIG(referee.getUpdatedAt()));
        String refereeName = referee.getRefereeName();
        if (refereeName == null || StringsKt.isBlank(refereeName)) {
            referee.setRefereeName(referee.getRefereeMobileNo());
        }
        referee.setRefereeNameInitials(m9CVKvQy(referee.getRefereeName()));
        quq9gmL(referee);
    }

    public final void nimiGA(p720xm.MY3jR result, XR9Xco referralStatus) {
        int i10 = MY3jR.eszJ2B0a[result.zDWsfFRp().ordinal()];
        if (i10 == 1) {
            Gyx10a gyx10a = (Gyx10a) result.eszJ2B0a();
            if (gyx10a != null) {
                pdXyh7Bq(gyx10a, referralStatus);
                return;
            }
            return;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        NetworkCustomError networkCustomErrorAXYSYCVY = result.aXYSYCVY();
        if (networkCustomErrorAXYSYCVY != null) {
            this.networkCustomError = networkCustomErrorAXYSYCVY;
        }
        String status = referralStatus.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        gmzPK(-1, 0, status);
    }

    public final void njNibPNp(boolean z10) {
        this.isLoading = z10;
    }

    public final void pVONR3(ContactModel contact, ArrayList referees) {
        Iterator it2 = referees.iterator();
        while (it2.hasNext()) {
            net.one97.paytm.referral.model.SFMiYa sFMiYa = (net.one97.paytm.referral.model.SFMiYa) it2.next();
            String refereeMobileNo = sFMiYa.getRefereeMobileNo();
            if (refereeMobileNo != null && refereeMobileNo.length() != 0 && StringsKt.contains((CharSequence) contact.getPhone(), (CharSequence) refereeMobileNo, true)) {
                String name = contact.getName();
                if (name != null && !StringsKt.isBlank(name)) {
                    sFMiYa.setRefereeName(contact.getName());
                    sFMiYa.setRefereeNameInitials(m9CVKvQy(sFMiYa.getRefereeName()));
                }
                String photoUri = contact.getPhotoUri();
                if (photoUri != null && !StringsKt.isBlank(photoUri)) {
                    sFMiYa.setRefereeImgUrl(contact.getPhotoUri());
                }
            }
        }
    }

    public final void pdXyh7Bq(Gyx10a resultData, XR9Xco referralStatus) {
        VI3TfJlk data = resultData.getData();
        if (data != null) {
            this.hasNext = data.isHasNext();
            String excludeIds = data.getExcludeIds();
            if (excludeIds == null) {
                excludeIds = "";
            }
            this.excludeIds = excludeIds;
            String beforeId = data.getBeforeId();
            this.beforeId = beforeId != null ? beforeId : "";
            String status = referralStatus.getStatus();
            Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
            fgJ48(data, status);
        }
        c7h0nDNJ(resultData, referralStatus);
    }

    public final void quq9gmL(net.one97.paytm.referral.model.SFMiYa referee) {
        String str;
        Pair pairGW1Jxr = gW1Jxr(referee.getCta(), referee.getCtaQuestion());
        if (pairGW1Jxr == null || (str = (String) pairGW1Jxr.getFirst()) == null) {
            str = "";
        }
        referee.setCtaUIString(new SpannableString(str));
        if (pairGW1Jxr != null) {
            String str2 = (String) pairGW1Jxr.component1();
            referee.setCtaStartPosition(((Number) pairGW1Jxr.component2()).intValue());
            referee.setCtaEndPosition(str2.length());
        }
    }

    public final ArrayList rq4qoQ(ArrayList referees) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = referees.iterator();
        while (it2.hasNext()) {
            net.one97.paytm.referral.model.SFMiYa sFMiYa = (net.one97.paytm.referral.model.SFMiYa) it2.next();
            String refereeMobileNo = sFMiYa.getRefereeMobileNo();
            String strF65E22u = "";
            if (refereeMobileNo == null) {
                refereeMobileNo = "";
            }
            if (hE6Cgm(refereeMobileNo)) {
                strF65E22u = f65E22u(refereeMobileNo);
            }
            sFMiYa.setSanitisedNumber(strF65E22u);
            arrayList.add(refereeMobileNo);
        }
        return arrayList;
    }

    public final boolean sTQ00MK(String reward) {
        return (reward == null || StringsKt.isBlank(reward) || Intrinsics.areEqual(reward, "0") || Intrinsics.areEqual(reward, "₹0")) ? false : true;
    }

    public final void vo5p9AUA(ArrayList referees) {
        ArrayList<net.one97.paytm.referral.model.SFMiYa> referrals;
        Intrinsics.checkNotNullParameter(referees, "referees");
        Iterator it2 = referees.iterator();
        while (it2.hasNext()) {
            nDrscDv((net.one97.paytm.referral.model.SFMiYa) it2.next());
        }
        VI3TfJlk data = this.refereeListData.getData();
        if (data == null || (referrals = data.getReferrals()) == null) {
            return;
        }
        referrals.addAll(referees);
    }

    /* JADX INFO: renamed from: w3z30k, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final void xAtQNfA() {
        if (this.refereeListData.getData() == null) {
            this.refereeListData.setData(new VI3TfJlk());
        }
        if (this.refereeListData.getData().getReferrals() == null) {
            this.refereeListData.getData().setReferrals(new ArrayList<>());
        }
    }

    public final void z4RQA(net.one97.paytm.referral.model.SFMiYa referee) {
        ArrayList<Bv3FS> collectibleList = referee.getCollectibleList();
        if (collectibleList == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectibleList) {
            Bv3FS bv3FS = (Bv3FS) obj;
            if (Intrinsics.areEqual(bv3FS != null ? Integer.valueOf(bv3FS.getMaxCount()) : null, bv3FS != null ? Integer.valueOf(bv3FS.getRedeemed()) : null)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        collectibleList.clear();
        collectibleList.addAll(list2);
        collectibleList.addAll(list);
    }
}
