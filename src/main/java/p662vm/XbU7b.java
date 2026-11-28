package p662vm;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.paytm.network.model.NetworkCustomError;
import g13xi.W7Cnq5;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.referral.model.AXWzg4r;
import net.one97.paytm.referral.model.HicDZW;
import net.one97.paytm.referral.model.JQAVH;
import net.one97.paytm.referral.utility.GU39Hcg;
import net.one97.paytm.referral.viewmodel.ContactReferralViewModel;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b implements net.one97.paytm.referral.utility.AAnYcst {
    public static Function1 ca3iT;
    public static ContactReferralViewModel gmzPK;
    public static Function1 vskcqLTQ;
    public static String xINpNt2d;
    public static AppCompatActivity zYD7SXW6;
    public static boolean zigsCJW;
    public final /* synthetic */ net.one97.paytm.referral.utility.MY3jR njNibPNp = new net.one97.paytm.referral.utility.MY3jR(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()));
    public static final XbU7b vo5p9AUA = new XbU7b();
    public static String fdmP9GD = "Activity not found.";
    public static String pz7TsV = "";
    public static String dNE3s = "";
    public static String i2VlO = "";
    public static String bBHqyf = "";
    public static final Function2 xnFvJEz = new Function2() { // from class: vm.MY3jR
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return XbU7b.rJCQt16((String) obj, ((Integer) obj2).intValue());
        }
    };
    public static final Function1 cOkM2 = new Function1() { // from class: vm.AAnYcst
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return XbU7b.c1pvtY((String) obj);
        }
    };
    public static final int sRtu3PUY = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(JQAVH otherCampaignLink) {
            String shortUrl;
            Intrinsics.checkNotNullParameter(otherCampaignLink, "otherCampaignLink");
            HicDZW data = otherCampaignLink.getData();
            if (data == null || (shortUrl = data.getShortUrl()) == null) {
                XbU7b.vo5p9AUA.sMxPLer(otherCampaignLink);
                return;
            }
            if (StringsKt.isBlank(shortUrl)) {
                XbU7b.vo5p9AUA.sMxPLer(otherCampaignLink);
                return;
            }
            ContactReferralViewModel contactReferralViewModel = XbU7b.gmzPK;
            if (contactReferralViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                contactReferralViewModel = null;
            }
            contactReferralViewModel.p7HVIC(shortUrl);
            XbU7b.vo5p9AUA.eTQUrp();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends BaseTransientBottomBar.Gyx10a {
        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.Gyx10a
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(Snackbar snackbar, int i10) {
            super.eszJ2B0a(snackbar, i10);
            AppCompatActivity appCompatActivity = XbU7b.zYD7SXW6;
            if (appCompatActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                appCompatActivity = null;
            }
            appCompatActivity.finish();
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.Gyx10a
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(Snackbar snackbar) {
            super.aXYSYCVY(snackbar);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements IVerticalCallbackListener {
        public final /* synthetic */ Function1 eszJ2B0a;

        public MY3jR(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Pair data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Function1 function1 = this.eszJ2B0a;
            String string = StringsKt.trim((CharSequence) data.getSecond()).toString();
            if (string.length() <= 0) {
                string = null;
            }
            function1.invoke(string);
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel errorModel) {
            Intrinsics.checkNotNullParameter(errorModel, "errorModel");
            this.eszJ2B0a.invoke(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd {
        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NetworkCustomError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            XbU7b xbU7b = XbU7b.vo5p9AUA;
            AppCompatActivity appCompatActivity = XbU7b.zYD7SXW6;
            if (appCompatActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                appCompatActivity = null;
            }
            String string = appCompatActivity.getString(Mp.HicDZW.referral_helper_network_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            xbU7b.bsO5Vo(string);
        }
    }

    public static final Unit c1pvtY(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return Unit.INSTANCE;
    }

    public static final void mK94T(Integer num) {
        if (num == null || num.intValue() != 201) {
            if (num != null && num.intValue() == 200) {
                vo5p9AUA.q1ORKN();
                return;
            }
            return;
        }
        XbU7b xbU7b = vo5p9AUA;
        AppCompatActivity appCompatActivity = zYD7SXW6;
        if (appCompatActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity = null;
        }
        String string = appCompatActivity.getString(Mp.HicDZW.referral_helper_no_offer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        xbU7b.bsO5Vo(string);
    }

    public static final Unit mTWLV(String str, String str2, String str3, String str4, String str5, net.one97.paytm.vipcashback.helper.HicDZW hicDZW, int i10, String str6) {
        HashMap mapEszJ2B0a = net.one97.paytm.referral.utility.LNd998w.eszJ2B0a.eszJ2B0a(str, str2, str6, str3, str4, str5, dNE3s);
        AppCompatActivity appCompatActivity = zYD7SXW6;
        if (appCompatActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity = null;
        }
        hicDZW.generateBrandedLink(appCompatActivity, "Invite", mapEszJ2B0a, xnFvJEz, i10);
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        vo5p9AUA.uYRSwDm("");
        return Unit.INSTANCE;
    }

    private final void qLLw0g(String str) {
        ContactReferralViewModel contactReferralViewModel = null;
        AppCompatActivity appCompatActivity = null;
        if (!StringsKt.startsWith$default(str, "https://p.paytm.me", false, 2, (Object) null)) {
            AppCompatActivity appCompatActivity2 = zYD7SXW6;
            if (appCompatActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            } else {
                appCompatActivity = appCompatActivity2;
            }
            String string = appCompatActivity.getString(Mp.HicDZW.referral_helper_error_url);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            bsO5Vo(string);
            return;
        }
        ContactReferralViewModel contactReferralViewModel2 = gmzPK;
        if (contactReferralViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel2 = null;
        }
        contactReferralViewModel2.cD2sVQK(str);
        ContactReferralViewModel contactReferralViewModel3 = gmzPK;
        if (contactReferralViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
        } else {
            contactReferralViewModel = contactReferralViewModel3;
        }
        contactReferralViewModel.p7HVIC(str);
        eTQUrp();
    }

    public static final Unit rJCQt16(String url, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        vo5p9AUA.qLLw0g(url);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sMxPLer(JQAVH jqavh) {
        HicDZW data;
        String link;
        if (jqavh == null || (data = jqavh.getData()) == null || (link = data.getLink()) == null) {
            return;
        }
        XbU7b xbU7b = vo5p9AUA;
        ContactReferralViewModel contactReferralViewModel = gmzPK;
        if (contactReferralViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel = null;
        }
        xbU7b.yxejkub(link, 304, contactReferralViewModel.kwniG());
    }

    private final void uTIfLNK0() {
        ContactReferralViewModel contactReferralViewModel = gmzPK;
        ContactReferralViewModel contactReferralViewModel2 = null;
        if (contactReferralViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel = null;
        }
        HashMap mapAVvcBYIN = contactReferralViewModel.aVvcBYIN();
        if (mapAVvcBYIN != null) {
            ContactReferralViewModel contactReferralViewModel3 = gmzPK;
            if (contactReferralViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                contactReferralViewModel3 = null;
            }
            net.one97.paytm.referral.model.MY3jR mY3jR = (net.one97.paytm.referral.model.MY3jR) mapAVvcBYIN.get(contactReferralViewModel3.kwniG());
            if (mY3jR != null) {
                String shortUrl = mY3jR.getShortUrl();
                if (shortUrl == null || StringsKt.isBlank(shortUrl)) {
                    ContactReferralViewModel contactReferralViewModel4 = gmzPK;
                    if (contactReferralViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                    } else {
                        contactReferralViewModel2 = contactReferralViewModel4;
                    }
                    contactReferralViewModel2.e6rmnLZn();
                    return;
                }
                ContactReferralViewModel contactReferralViewModel5 = gmzPK;
                if (contactReferralViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                } else {
                    contactReferralViewModel2 = contactReferralViewModel5;
                }
                String shortUrl2 = mY3jR.getShortUrl();
                Intrinsics.checkNotNullExpressionValue(shortUrl2, "getShortUrl(...)");
                contactReferralViewModel2.p7HVIC(shortUrl2);
                vo5p9AUA.eTQUrp();
            }
        }
    }

    private final void yxejkub(final String str, final int i10, final String str2) {
        String string;
        final net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = N1vNRFSd.eLbhX59K();
        ContactReferralViewModel contactReferralViewModel = gmzPK;
        if (contactReferralViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel = null;
        }
        final String strMtvoSHYx = contactReferralViewModel.mtvoSHYx();
        ContactReferralViewModel contactReferralViewModel2 = gmzPK;
        if (contactReferralViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel2 = null;
        }
        final String strYtuWpJ = contactReferralViewModel2.ytuWpJ();
        AppCompatActivity appCompatActivity = zYD7SXW6;
        if (appCompatActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity = null;
        }
        String userId = hicDZWELbhX59K.getUserId(appCompatActivity);
        final String str3 = (userId == null || (string = StringsKt.trim((CharSequence) userId).toString()) == null || string.length() <= 0) ? null : string;
        hicDZWELbhX59K.getUserNameFromHomeUtil(new MY3jR(new Function1() { // from class: vm.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.mTWLV(str, str2, strMtvoSHYx, strYtuWpJ, str3, hicDZWELbhX59K, i10, (String) obj);
            }
        }));
    }

    public final void bsO5Vo(String str) {
        AppCompatActivity appCompatActivity;
        if (ca3iT != null) {
            uYRSwDm("");
            return;
        }
        AppCompatActivity appCompatActivity2 = zYD7SXW6;
        ContactReferralViewModel contactReferralViewModel = null;
        if (appCompatActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity = null;
        } else {
            appCompatActivity = appCompatActivity2;
        }
        String str2 = pz7TsV;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = i2VlO;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = dNE3s;
        if (str4 == null) {
            str4 = "";
        }
        mnnFu(appCompatActivity, "Referral other vertical", "share_failure", CollectionsKt.arrayListOf(str2, str3, str4, ""), "/referral_third_party_integration", "referral");
        ContactReferralViewModel contactReferralViewModel2 = gmzPK;
        if (contactReferralViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
        } else {
            contactReferralViewModel = contactReferralViewModel2;
        }
        contactReferralViewModel.vtWRdB6();
        if (zigsCJW) {
            nyeBEo(str);
            return;
        }
        Function1 function1 = vskcqLTQ;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    public final void eImdmIyv(AppCompatActivity activity, String tag, String contactNumber, String verticleName, String utm_source, Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(contactNumber, "contactNumber");
        Intrinsics.checkNotNullParameter(verticleName, "verticleName");
        Intrinsics.checkNotNullParameter(utm_source, "utm_source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity.isDestroyed()) {
            if (ca3iT != null) {
                uYRSwDm("");
                return;
            } else {
                if (zigsCJW) {
                    return;
                }
                callback.invoke(fdmP9GD);
                return;
            }
        }
        gmzPK = (ContactReferralViewModel) net.one97.paytm.referral.utility.RFQ3AA8.eLbhX59K(activity, ContactReferralViewModel.class);
        zYD7SXW6 = activity;
        xINpNt2d = contactNumber;
        vskcqLTQ = callback;
        pz7TsV = verticleName;
        dNE3s = utm_source;
        i2VlO = tag;
        if (StringsKt.isBlank(tag)) {
            String string = activity.getString(Mp.HicDZW.referral_helper_tag_not_found);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            bsO5Vo(string);
            return;
        }
        ContactReferralViewModel contactReferralViewModel = null;
        if (StringsKt.isBlank(verticleName)) {
            AppCompatActivity appCompatActivity = zYD7SXW6;
            if (appCompatActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                appCompatActivity = null;
            }
            pz7TsV = appCompatActivity.getLocalClassName();
        }
        ContactReferralViewModel contactReferralViewModel2 = gmzPK;
        if (contactReferralViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel2 = null;
        }
        if (!Intrinsics.areEqual(contactReferralViewModel2.getCurrentTag(), tag)) {
            ContactReferralViewModel contactReferralViewModel3 = gmzPK;
            if (contactReferralViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                contactReferralViewModel3 = null;
            }
            contactReferralViewModel3.vtWRdB6();
        }
        ContactReferralViewModel contactReferralViewModel4 = gmzPK;
        if (contactReferralViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel4 = null;
        }
        if (contactReferralViewModel4.rJf1uA1G().length() == 0) {
            ContactReferralViewModel contactReferralViewModel5 = gmzPK;
            if (contactReferralViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                contactReferralViewModel5 = null;
            }
            String strJQ1un5PA = Lx1jI.jQ1un5PA(activity);
            if (strJQ1un5PA == null) {
                strJQ1un5PA = "";
            }
            contactReferralViewModel5.x2wCHV(strJQ1un5PA);
        }
        ContactReferralViewModel contactReferralViewModel6 = gmzPK;
        if (contactReferralViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel6 = null;
        }
        contactReferralViewModel6.getCampaignStatus().observe(activity, new RNKsLmd() { // from class: vm.RFQ3AA8
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                XbU7b.mK94T((Integer) obj);
            }
        });
        ContactReferralViewModel contactReferralViewModel7 = gmzPK;
        if (contactReferralViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel7 = null;
        }
        contactReferralViewModel7.getOtherCampaignLink().observe(activity, new AAnYcst());
        ContactReferralViewModel contactReferralViewModel8 = gmzPK;
        if (contactReferralViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel8 = null;
        }
        AfGFIA afGFIAPOWyalWZ = contactReferralViewModel8.getNetworkCustomErrorCode();
        AppCompatActivity appCompatActivity2 = zYD7SXW6;
        if (appCompatActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity2 = null;
        }
        afGFIAPOWyalWZ.observe(appCompatActivity2, new RFQ3AA8());
        ContactReferralViewModel contactReferralViewModel9 = gmzPK;
        if (contactReferralViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
        } else {
            contactReferralViewModel = contactReferralViewModel9;
        }
        contactReferralViewModel.cS1hSU(tag, "", GU39Hcg.eszJ2B0a(activity, Tp.N1vNRFSd.eszJ2B0a.zgyCN88q()));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void eTQUrp() {
        AppCompatActivity appCompatActivity;
        ArrayList<net.one97.paytm.referral.model.LNd998w> campaigns;
        ContactReferralViewModel contactReferralViewModel = null;
        generatedUrl = null;
        generatedUrl = null;
        String generatedUrl = null;
        AppCompatActivity appCompatActivity2 = null;
        AppCompatActivity appCompatActivity3 = null;
        AppCompatActivity appCompatActivity4 = null;
        AppCompatActivity appCompatActivity5 = null;
        if (ca3iT != null) {
            XbU7b xbU7b = vo5p9AUA;
            ContactReferralViewModel contactReferralViewModel2 = gmzPK;
            if (contactReferralViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                contactReferralViewModel2 = null;
            }
            AXWzg4r aXWzg4rMVdmkF = contactReferralViewModel2.mVdmkF();
            if (aXWzg4rMVdmkF != null && (campaigns = aXWzg4rMVdmkF.getCampaigns()) != null) {
                ContactReferralViewModel contactReferralViewModel3 = gmzPK;
                if (contactReferralViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                    contactReferralViewModel3 = null;
                }
                net.one97.paytm.referral.model.LNd998w lNd998w = campaigns.get(contactReferralViewModel3.getCampaignPosition());
                if (lNd998w != null) {
                    generatedUrl = lNd998w.getGeneratedUrl();
                }
            }
            xbU7b.uYRSwDm(generatedUrl != null ? generatedUrl : "");
            return;
        }
        AppCompatActivity appCompatActivity6 = zYD7SXW6;
        if (appCompatActivity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity = null;
        } else {
            appCompatActivity = appCompatActivity6;
        }
        String str = pz7TsV;
        if (str == null) {
            str = "";
        }
        String str2 = i2VlO;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = dNE3s;
        if (str3 == null) {
            str3 = "";
        }
        mnnFu(appCompatActivity, "Referral other vertical", "share_success", CollectionsKt.arrayListOf(str, str2, str3, ""), "/referral_third_party_integration", "referral");
        HashMap map = new HashMap();
        ContactReferralViewModel contactReferralViewModel4 = gmzPK;
        if (contactReferralViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel4 = null;
        }
        map.put("campaign", contactReferralViewModel4.kwniG());
        map.put("afVerifier", "referral");
        net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = N1vNRFSd.eLbhX59K();
        AppCompatActivity appCompatActivity7 = zYD7SXW6;
        if (appCompatActivity7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity7 = null;
        }
        hicDZWELbhX59K.sendReferralAppFlyerEvent(appCompatActivity7, "referral_share_" + pz7TsV, map);
        if (Intrinsics.areEqual(bBHqyf, "more")) {
            net.one97.paytm.referral.utility.Lx1jI lx1jI = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
            ContactReferralViewModel contactReferralViewModel5 = gmzPK;
            if (contactReferralViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                contactReferralViewModel5 = null;
            }
            AppCompatActivity appCompatActivity8 = zYD7SXW6;
            if (appCompatActivity8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                appCompatActivity8 = null;
            }
            String string = appCompatActivity8.getString(Mp.HicDZW.referral_share_prefix);
            String strL7N8t = contactReferralViewModel5.l7N8t(false, string != null ? string : "");
            AppCompatActivity appCompatActivity9 = zYD7SXW6;
            if (appCompatActivity9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            } else {
                appCompatActivity2 = appCompatActivity9;
            }
            lx1jI.uYRSwDm(strL7N8t, appCompatActivity2);
            return;
        }
        ContactReferralViewModel contactReferralViewModel6 = gmzPK;
        if (contactReferralViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel6 = null;
        }
        String str4 = xINpNt2d;
        if (str4 == null) {
            str4 = "";
        }
        String strF65E22u = contactReferralViewModel6.f65E22u(str4);
        String str5 = xINpNt2d;
        if (str5 == null || StringsKt.isBlank(str5)) {
            net.one97.paytm.referral.utility.Lx1jI lx1jI2 = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
            AppCompatActivity appCompatActivity10 = zYD7SXW6;
            if (appCompatActivity10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                appCompatActivity10 = null;
            }
            if (!lx1jI2.osx7Pl0E("com.whatsapp", appCompatActivity10)) {
                ContactReferralViewModel contactReferralViewModel7 = gmzPK;
                if (contactReferralViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                    contactReferralViewModel7 = null;
                }
                AppCompatActivity appCompatActivity11 = zYD7SXW6;
                if (appCompatActivity11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                    appCompatActivity11 = null;
                }
                String string2 = appCompatActivity11.getString(Mp.HicDZW.referral_share_prefix);
                String strL7N8t2 = contactReferralViewModel7.l7N8t(false, string2 != null ? string2 : "");
                AppCompatActivity appCompatActivity12 = zYD7SXW6;
                if (appCompatActivity12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                } else {
                    appCompatActivity5 = appCompatActivity12;
                }
                lx1jI2.uYRSwDm(strL7N8t2, appCompatActivity5);
                return;
            }
            ContactReferralViewModel contactReferralViewModel8 = gmzPK;
            if (contactReferralViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                contactReferralViewModel8 = null;
            }
            AppCompatActivity appCompatActivity13 = zYD7SXW6;
            if (appCompatActivity13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                appCompatActivity13 = null;
            }
            String string3 = appCompatActivity13.getString(Mp.HicDZW.referral_share_prefix);
            String strL7N8t3 = contactReferralViewModel8.l7N8t(false, string3 != null ? string3 : "");
            AppCompatActivity appCompatActivity14 = zYD7SXW6;
            if (appCompatActivity14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                appCompatActivity14 = null;
            }
            ContactReferralViewModel contactReferralViewModel9 = gmzPK;
            if (contactReferralViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            } else {
                contactReferralViewModel = contactReferralViewModel9;
            }
            lx1jI2.sMxPLer(strL7N8t3, appCompatActivity14, contactReferralViewModel.jG8vLKI());
            return;
        }
        net.one97.paytm.referral.utility.Lx1jI lx1jI3 = net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a;
        AppCompatActivity appCompatActivity15 = zYD7SXW6;
        if (appCompatActivity15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity15 = null;
        }
        if (!lx1jI3.osx7Pl0E("com.whatsapp", appCompatActivity15)) {
            ContactReferralViewModel contactReferralViewModel10 = gmzPK;
            if (contactReferralViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
                contactReferralViewModel10 = null;
            }
            AppCompatActivity appCompatActivity16 = zYD7SXW6;
            if (appCompatActivity16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
                appCompatActivity16 = null;
            }
            String string4 = appCompatActivity16.getString(Mp.HicDZW.referral_share_prefix);
            String strL7N8t4 = contactReferralViewModel10.l7N8t(false, string4 != null ? string4 : "");
            AppCompatActivity appCompatActivity17 = zYD7SXW6;
            if (appCompatActivity17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            } else {
                appCompatActivity3 = appCompatActivity17;
            }
            lx1jI3.uYRSwDm(strL7N8t4, appCompatActivity3);
            return;
        }
        ContactReferralViewModel contactReferralViewModel11 = gmzPK;
        if (contactReferralViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel11 = null;
        }
        AppCompatActivity appCompatActivity18 = zYD7SXW6;
        if (appCompatActivity18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity18 = null;
        }
        String string5 = appCompatActivity18.getString(Mp.HicDZW.referral_share_prefix);
        String strL7N8t5 = contactReferralViewModel11.l7N8t(false, string5 != null ? string5 : "");
        ContactReferralViewModel contactReferralViewModel12 = gmzPK;
        if (contactReferralViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel12 = null;
        }
        String strJG8vLKI = contactReferralViewModel12.jG8vLKI();
        ContactReferralViewModel contactReferralViewModel13 = gmzPK;
        if (contactReferralViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            contactReferralViewModel13 = null;
        }
        String strF65E22u2 = contactReferralViewModel13.f65E22u(strF65E22u);
        AppCompatActivity appCompatActivity19 = zYD7SXW6;
        if (appCompatActivity19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
        } else {
            appCompatActivity4 = appCompatActivity19;
        }
        lx1jI3.dUI84(strL7N8t5, strJG8vLKI, strF65E22u2, appCompatActivity4);
    }

    public final void jAM6dcNA(AppCompatActivity activity, String tag, String contactNumber, String verticleName, String utm_source) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(contactNumber, "contactNumber");
        Intrinsics.checkNotNullParameter(verticleName, "verticleName");
        Intrinsics.checkNotNullParameter(utm_source, "utm_source");
        ca3iT = null;
        zigsCJW = true;
        bBHqyf = "";
        eImdmIyv(activity, tag, contactNumber, verticleName, utm_source, cOkM2);
    }

    @Override // net.one97.paytm.referral.utility.AAnYcst
    public void mnnFu(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        this.njNibPNp.mnnFu(context, str, str2, arrayList, str3, str4);
    }

    public final void nyeBEo(String str) {
        View decorView;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        AppCompatActivity appCompatActivity = zYD7SXW6;
        AppCompatActivity appCompatActivity2 = null;
        if (appCompatActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
            appCompatActivity = null;
        }
        Window window = appCompatActivity.getWindow();
        ViewGroup viewGroup = (window == null || (decorView = window.getDecorView()) == null) ? null : (ViewGroup) decorView.findViewById(R.id.content);
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.view.ViewGroup");
        BaseTransientBottomBar baseTransientBottomBarRtsRj = Snackbar.e13FQ6(viewGroup, str, 0).rtsRj(new LNd998w());
        Intrinsics.checkNotNullExpressionValue(baseTransientBottomBarRtsRj, "addCallback(...)");
        Snackbar snackbar = (Snackbar) baseTransientBottomBarRtsRj;
        View viewEgsKh = snackbar.egsKh();
        Intrinsics.checkNotNullExpressionValue(viewEgsKh, "getView(...)");
        AppCompatActivity appCompatActivity3 = zYD7SXW6;
        if (appCompatActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callingActivity");
        } else {
            appCompatActivity2 = appCompatActivity3;
        }
        viewEgsKh.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(appCompatActivity2, Mp.LNd998w.color_FF9D00));
        View viewFindViewById = viewEgsKh.findViewById(W7Cnq5.snackbar_text);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        textView.setTextColor(-1);
        textView.setTextAlignment(4);
        textView.setAllCaps(false);
        textView.setTextSize(2, 14.0f);
        snackbar.kOOHmYh();
    }

    public final void oyaOvpOs(AppCompatActivity activity, String tag, String contactNumber, String verticleName, String utm_source, Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(contactNumber, "contactNumber");
        Intrinsics.checkNotNullParameter(verticleName, "verticleName");
        Intrinsics.checkNotNullParameter(utm_source, "utm_source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ca3iT = callback;
        zigsCJW = false;
        bBHqyf = "";
        eImdmIyv(activity, tag, contactNumber, verticleName, utm_source, new Function1() { // from class: vm.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.n84TFkA9((String) obj);
            }
        });
    }

    public final void q1ORKN() {
        uTIfLNK0();
    }

    public final void rtsRj(AppCompatActivity activity, String tag, String contactNumber, String verticleName, String utm_source, String screenTag) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(contactNumber, "contactNumber");
        Intrinsics.checkNotNullParameter(verticleName, "verticleName");
        Intrinsics.checkNotNullParameter(utm_source, "utm_source");
        Intrinsics.checkNotNullParameter(screenTag, "screenTag");
        ca3iT = null;
        zigsCJW = true;
        bBHqyf = screenTag;
        eImdmIyv(activity, tag, contactNumber, verticleName, utm_source, cOkM2);
    }

    public final void uYRSwDm(String str) {
        Function1 function1 = ca3iT;
        if (function1 == null) {
            return;
        }
        ContactReferralViewModel contactReferralViewModel = null;
        ca3iT = null;
        ContactReferralViewModel contactReferralViewModel2 = gmzPK;
        if (contactReferralViewModel2 != null) {
            if (contactReferralViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactReferralViewModel");
            } else {
                contactReferralViewModel = contactReferralViewModel2;
            }
            contactReferralViewModel.vtWRdB6();
        }
        function1.invoke(str);
    }
}
