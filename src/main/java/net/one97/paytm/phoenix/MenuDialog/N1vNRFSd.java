package net.one97.paytm.phoenix.MenuDialog;

import Fi.JQAVH;
import Li.Gyx10a;
import Si.O5Z56VT6;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.H8UuVVi;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.XR9Xco;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.PhoenixMenuDialogItems;
import net.one97.paytm.phoenix.data.PhoenixMiniAppDialogItems;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProvider;
import net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProviderCallback;
import net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p184g0.JD.AKXHYEfN;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001OB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0080@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010$\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010$\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0004J\u0019\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R/\u0010>\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u000108j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`98BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010K\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lnet/one97/paytm/phoenix/MenuDialog/N1vNRFSd;", "Lsd/GU39Hcg;", "Lnet/one97/paytm/phoenix/MenuDialog/AAnYcst$MY3jR;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lnet/one97/paytm/phoenix/data/PhoenixMenuDialogItems;", "bottomSheetItem", "lMYBjm1Z", "(Lnet/one97/paytm/phoenix/data/PhoenixMenuDialogItems;)V", "", "wPmIc", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDestroy", "onDetach", "Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "eventPubSubManager", "kizXFy", "(Lnet/one97/paytm/phoenix/manager/EventPubSubManager;)V", "oBgel", "(Landroid/view/View;)V", "newDeepLink", "oXxpXY", "(Lnet/one97/paytm/phoenix/data/PhoenixMenuDialogItems;Ljava/lang/String;)V", "Lnet/one97/paytm/phoenix/data/PhoenixMiniAppDialogItems;", "miniAppDialogData", "ncaY0ovd", "(Lnet/one97/paytm/phoenix/data/PhoenixMiniAppDialogItems;Ljava/lang/String;)V", "yhZm6", "zECWbFJ", "deeplink", "Lorg/json/JSONObject;", "eKMa02P", "(Ljava/lang/String;)Lorg/json/JSONObject;", "LLi/Gyx10a;", "njNibPNp", "LLi/Gyx10a;", "binding", "vo5p9AUA", "Ljava/lang/String;", "logTag", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "gmzPK", "Lkotlin/Lazy;", "dxmdhl6", "()Ljava/util/ArrayList;", "menuItemsList", "Lnet/one97/paytm/phoenix/MenuDialog/AAnYcst;", "zYD7SXW6", "Lnet/one97/paytm/phoenix/MenuDialog/AAnYcst;", "dialogSheetAdapter", "xINpNt2d", "Lnet/one97/paytm/phoenix/data/PhoenixMiniAppDialogItems;", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "fdmP9GD", "Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "phoenixContainerActivityViewModel", "vskcqLTQ", "Lnet/one97/paytm/phoenix/data/PhoenixMenuDialogItems;", "logoutModel", "pz7TsV", "Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "dNE3s", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends p562sd.GU39Hcg implements net.one97.paytm.phoenix.MenuDialog.AAnYcst.MY3jR {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i2VlO = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy menuItemsList;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Gyx10a binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public EventPubSubManager eventPubSubManager;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String logTag;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public PhoenixMenuDialogItems logoutModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public PhoenixMiniAppDialogItems miniAppDialogData;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public net.one97.paytm.phoenix.MenuDialog.AAnYcst dialogSheetAdapter;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.wPmIc(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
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

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.MenuDialog.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final N1vNRFSd eszJ2B0a(PhoenixMiniAppDialogItems miniDialogData, ArrayList menuItemsList) {
            Intrinsics.checkNotNullParameter(miniDialogData, "miniDialogData");
            Intrinsics.checkNotNullParameter(menuItemsList, "menuItemsList");
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            Bundle bundle = new Bundle();
            bundle.putSerializable("data", miniDialogData);
            bundle.putParcelableArrayList(AKXHYEfN.SBHcICIqY, menuItemsList);
            n1vNRFSd.setArguments(bundle);
            return n1vNRFSd;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.MenuDialog.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1817N1vNRFSd implements PhoenixGenerateShortLinkProviderCallback {
        public final /* synthetic */ FragmentActivity aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        public C1817N1vNRFSd(FragmentActivity fragmentActivity, String str) {
            this.aXYSYCVY = fragmentActivity;
            this.eLbhX59K = str;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProviderCallback
        public void onResult(Object shortLink) {
            Intrinsics.checkNotNullParameter(shortLink, "shortLink");
            YcaGN.eszJ2B0a.eszJ2B0a(N1vNRFSd.this.logTag, "shortLink: " + shortLink);
            if (!(shortLink instanceof String) || TextUtils.isEmpty((CharSequence) shortLink)) {
                return;
            }
            Intent intent = new Intent();
            String str = this.eLbhX59K;
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", "Try " + str + " on Paytm Mini Apps: " + shortLink);
            intent.setType("text/plain");
            this.aXYSYCVY.startActivity(Intent.createChooser(intent, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ PhoenixMenuDialogItems $bottomSheetItem;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(PhoenixMenuDialogItems phoenixMenuDialogItems, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$bottomSheetItem = phoenixMenuDialogItems;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new RFQ3AA8(this.$bottomSheetItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            N1vNRFSd n1vNRFSd;
            PhoenixMenuDialogItems phoenixMenuDialogItems;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                n1vNRFSd = N1vNRFSd.this;
                PhoenixMenuDialogItems phoenixMenuDialogItems2 = this.$bottomSheetItem;
                this.L$0 = n1vNRFSd;
                this.L$1 = phoenixMenuDialogItems2;
                this.label = 1;
                Object objWPmIc = n1vNRFSd.wPmIc(this);
                if (objWPmIc == coroutine_suspended) {
                    return coroutine_suspended;
                }
                phoenixMenuDialogItems = phoenixMenuDialogItems2;
                obj = objWPmIc;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                phoenixMenuDialogItems = (PhoenixMenuDialogItems) this.L$1;
                n1vNRFSd = (N1vNRFSd) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            n1vNRFSd.oXxpXY(phoenixMenuDialogItems, (String) obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public N1vNRFSd() {
        String simpleName = N1vNRFSd.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.logTag = simpleName;
        this.menuItemsList = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.MenuDialog.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.tGEOvI2(this.njNibPNp);
            }
        });
    }

    public static final ArrayList tGEOvI2(N1vNRFSd n1vNRFSd) {
        Bundle arguments = n1vNRFSd.getArguments();
        if (arguments == null) {
            return null;
        }
        try {
            return Build.VERSION.SDK_INT >= 33 ? arguments.getParcelableArrayList("MENU_ITEMS_LIST", PhoenixMenuDialogItems.class) : arguments.getParcelableArrayList("MENU_ITEMS_LIST");
        } catch (Throwable th2) {
            YcaGN.eszJ2B0a.aXYSYCVY("PARCELABLE_ERROR", String.valueOf(th2.getMessage()));
            return null;
        }
    }

    public static final Unit zQo6G(N1vNRFSd n1vNRFSd, Boolean bool) {
        ArrayList arrayListDxmdhl6;
        Resources resources;
        net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ArrayList<PhoenixMenuDialogItems> arrayListDxmdhl7 = n1vNRFSd.dxmdhl6();
            if (arrayListDxmdhl7 != null) {
                for (PhoenixMenuDialogItems phoenixMenuDialogItems : arrayListDxmdhl7) {
                    String description = phoenixMenuDialogItems.getDescription();
                    FragmentActivity activity = n1vNRFSd.getActivity();
                    if (StringsKt.equals(description, (activity == null || (resources = activity.getResources()) == null) ? null : resources.getString(XR9Xco.jr_mini_apps_logout), true)) {
                        ArrayList arrayListDxmdhl8 = n1vNRFSd.dxmdhl6();
                        if (arrayListDxmdhl8 != null) {
                            arrayListDxmdhl8.remove(phoenixMenuDialogItems);
                        }
                        n1vNRFSd.logoutModel = phoenixMenuDialogItems;
                    }
                }
            }
            net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst2 = n1vNRFSd.dialogSheetAdapter;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialogSheetAdapter");
            } else {
                aAnYcst = aAnYcst2;
            }
            aAnYcst.notifyDataSetChanged();
        } else {
            ArrayList arrayListDxmdhl9 = n1vNRFSd.dxmdhl6();
            if (arrayListDxmdhl9 != null && !CollectionsKt.contains(arrayListDxmdhl9, n1vNRFSd.logoutModel)) {
                PhoenixMenuDialogItems phoenixMenuDialogItems2 = n1vNRFSd.logoutModel;
                if (phoenixMenuDialogItems2 != null && (arrayListDxmdhl6 = n1vNRFSd.dxmdhl6()) != null) {
                    arrayListDxmdhl6.add(phoenixMenuDialogItems2);
                }
                net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst3 = n1vNRFSd.dialogSheetAdapter;
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dialogSheetAdapter");
                } else {
                    aAnYcst = aAnYcst3;
                }
                aAnYcst.notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    public final ArrayList dxmdhl6() {
        return (ArrayList) this.menuItemsList.getValue();
    }

    public final JSONObject eKMa02P(String deeplink) throws JSONException {
        String str;
        List listSplit$default;
        JSONObject jSONObject = new JSONObject();
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.logTag, "splitDeeplink: " + deeplink);
        JSONObject jSONObject2 = new JSONObject();
        if (deeplink != null) {
            str = deeplink;
            listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null);
        } else {
            str = deeplink;
            listSplit$default = null;
        }
        Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        jSONObject.put("af_scheme", TypeIntrinsics.asMutableList(listSplit$default).get(0));
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("aId");
        String queryParameter2 = uri.getQueryParameter("data");
        jSONObject2.put("aId", queryParameter);
        jSONObject2.put("data", queryParameter2);
        jSONObject2.put("source", "Title_Bar_Share");
        ycaGN.eszJ2B0a(this.logTag, "splitDeeplink af_scheme_parameter: " + jSONObject2);
        jSONObject.put("af_scheme_parameter", jSONObject2.toString());
        jSONObject.put("af_url_parameter", "");
        jSONObject.put("af_dp", str);
        jSONObject.put("af_url", "");
        ycaGN.eszJ2B0a(this.logTag, "splitDeeplink jsonObject: " + jSONObject);
        return jSONObject;
    }

    public final void kizXFy(EventPubSubManager eventPubSubManager) {
        this.eventPubSubManager = eventPubSubManager;
    }

    @Override // net.one97.paytm.phoenix.MenuDialog.AAnYcst.MY3jR
    public void lMYBjm1Z(PhoenixMenuDialogItems bottomSheetItem) {
        Resources resources;
        Intrinsics.checkNotNullParameter(bottomSheetItem, "bottomSheetItem");
        String string = null;
        if (PhoenixCommonUtils.eszJ2B0a.gbFHS2(getActivity())) {
            RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(bottomSheetItem, null), 3, null);
        } else {
            FragmentActivity activity = getActivity();
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (resources = activity2.getResources()) != null) {
                string = resources.getString(XR9Xco.jr_mini_apps_no_internet_connectivity);
            }
            Toast.makeText(activity, string, 1).show();
        }
    }

    public final void ncaY0ovd(PhoenixMiniAppDialogItems miniAppDialogData, String newDeepLink) throws JSONException {
        JSONObject jSONObjectEKMa02P = eKMa02P(newDeepLink);
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObjectEKMa02P.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObjectEKMa02P.optString(next));
        }
        String appName = miniAppDialogData != null ? miniAppDialogData.getAppName() : null;
        JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixGenerateShortLinkProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixGenerateShortLinkProvider phoenixGenerateShortLinkProvider = (PhoenixGenerateShortLinkProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        FragmentActivity activity = getActivity();
        if (activity != null && phoenixGenerateShortLinkProvider != null) {
            phoenixGenerateShortLinkProvider.generateShortLink(activity, map, new C1817N1vNRFSd(activity, appName));
        }
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }

    public final void oBgel(View view) {
        this.dialogSheetAdapter = new net.one97.paytm.phoenix.MenuDialog.AAnYcst(dxmdhl6(), this);
        Gyx10a gyx10a = this.binding;
        net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst = null;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a = null;
        }
        RecyclerView recyclerView = gyx10a.vo5p9AUA;
        net.one97.paytm.phoenix.MenuDialog.AAnYcst aAnYcst2 = this.dialogSheetAdapter;
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogSheetAdapter");
        } else {
            aAnYcst = aAnYcst2;
        }
        recyclerView.setAdapter(aAnYcst);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
    }

    public final void oXxpXY(PhoenixMenuDialogItems bottomSheetItem, String newDeepLink) throws JSONException {
        Resources resources;
        Resources resources2;
        Resources resources3;
        String description = bottomSheetItem.getDescription();
        FragmentActivity activity = getActivity();
        String string = null;
        if (StringsKt.equals(description, (activity == null || (resources3 = activity.getResources()) == null) ? null : resources3.getString(XR9Xco.invite_friends), true)) {
            ncaY0ovd(this.miniAppDialogData, newDeepLink);
            return;
        }
        String description2 = bottomSheetItem.getDescription();
        FragmentActivity activity2 = getActivity();
        if (StringsKt.equals(description2, (activity2 == null || (resources2 = activity2.getResources()) == null) ? null : resources2.getString(XR9Xco.add_to_homescreen), true)) {
            yhZm6(this.miniAppDialogData, newDeepLink + "&source=Homescreen_Shortcut");
            return;
        }
        String description3 = bottomSheetItem.getDescription();
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (resources = activity3.getResources()) != null) {
            string = resources.getString(XR9Xco.jr_mini_apps_logout);
        }
        if (StringsKt.equals(description3, string, true)) {
            zECWbFJ();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("data") : null;
        this.miniAppDialogData = serializable instanceof PhoenixMiniAppDialogItems ? (PhoenixMiniAppDialogItems) serializable : null;
        setStyle(0, H8UuVVi.CustomBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Gyx10a gyx10aELbhX59K = Gyx10a.eLbhX59K(inflater, container, false);
        this.binding = gyx10aELbhX59K;
        if (gyx10aELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10aELbhX59K = null;
        }
        ConstraintLayout root = gyx10aELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(8388661);
        }
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "ondestroy");
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "onDetach");
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            window.setLayout(500, -2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        ZKBAd hideLogoutButton;
        Window window;
        Window window2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.phoenixContainerActivityViewModel = (PhoenixContainerActivityViewModel) new KpPYc30(fragmentActivityRequireActivity).zDWsfFRp(Reflection.getOrCreateKotlinClass(PhoenixContainerActivityViewModel.class));
        oBgel(view);
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window2 = dialog.getWindow()) == null) ? null : window2.getAttributes();
        if (attributes != null) {
            attributes.y = 60;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setAttributes(attributes);
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel == null || (hideLogoutButton = phoenixContainerActivityViewModel.getHideLogoutButton()) == null) {
            return;
        }
        hideLogoutButton.observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: net.one97.paytm.phoenix.MenuDialog.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.zQo6G(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0271  */
    /* JADX WARN: Code duplicated, block: B:58:0x0148  */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    /* JADX WARN: Code duplicated, block: B:64:0x0158  */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0167  */
    /* JADX WARN: Code duplicated, block: B:70:0x016c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x017c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:96:0x023b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0253  */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x0271, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x023b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, android.os.Bundle] */
    public final Object wPmIc(Continuation continuation) throws JSONException {
        AAnYcst aAnYcst;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        N1vNRFSd n1vNRFSd;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        YcaGN ycaGN;
        JSONObject jSONObject;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems;
        String qParam;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems2;
        String path;
        String strQLLw0g;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems3;
        String deeplink;
        T t10;
        List listAsMutableList;
        String str;
        String str2;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems4;
        String path2;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItems5;
        String qParam2;
        T bundle;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            YcaGN ycaGN2 = YcaGN.eszJ2B0a;
            String str3 = this.logTag;
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItems6 = this.miniAppDialogData;
            String shortlable = phoenixMiniAppDialogItems6 != null ? phoenixMiniAppDialogItems6.getShortlable() : null;
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItems7 = this.miniAppDialogData;
            String longLable = phoenixMiniAppDialogItems7 != null ? phoenixMiniAppDialogItems7.getLongLable() : null;
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItems8 = this.miniAppDialogData;
            String deeplink2 = phoenixMiniAppDialogItems8 != null ? phoenixMiniAppDialogItems8.getDeeplink() : null;
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItems9 = this.miniAppDialogData;
            String icon = phoenixMiniAppDialogItems9 != null ? phoenixMiniAppDialogItems9.getIcon() : null;
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItems10 = this.miniAppDialogData;
            String path3 = phoenixMiniAppDialogItems10 != null ? phoenixMiniAppDialogItems10.getPath() : null;
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItems11 = this.miniAppDialogData;
            ycaGN2.eszJ2B0a(str3, "data: " + shortlable + " " + longLable + " " + deeplink2 + " " + icon + " " + path3 + " " + (phoenixMiniAppDialogItems11 != null ? phoenixMiniAppDialogItems11.getQParam() : null));
            objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            objectRef2 = new Ref.ObjectRef();
            objectRef2.element = new Bundle();
            Bundle sParamsBundle = PhoenixManager.INSTANCE.getSParamsBundle();
            if (sParamsBundle == null || sParamsBundle.isEmpty()) {
                n1vNRFSd = this;
            } else {
                PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
                if (phoenixContainerActivityViewModel != null) {
                    aAnYcst.L$0 = this;
                    aAnYcst.L$1 = objectRef;
                    aAnYcst.L$2 = objectRef2;
                    aAnYcst.L$3 = objectRef2;
                    aAnYcst.label = 1;
                    Object objKHUok5hr = phoenixContainerActivityViewModel.kHUok5hr(aAnYcst);
                    if (objKHUok5hr == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef4 = objectRef2;
                    objectRef3 = objectRef4;
                    obj = objKHUok5hr;
                    n1vNRFSd = this;
                } else {
                    n1vNRFSd = this;
                    objectRef3 = objectRef2;
                }
                objectRef4 = objectRef2;
                bundle = new Bundle();
                objectRef4.element = bundle;
                objectRef2 = objectRef3;
            }
            ycaGN = YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a(n1vNRFSd.logTag, "key-value pair " + objectRef2.element);
            jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            phoenixCommonUtils.zDWsfFRp((Bundle) objectRef2.element, jSONObject2);
            jSONObject.put("sparams", jSONObject2);
            phoenixMiniAppDialogItems = n1vNRFSd.miniAppDialogData;
            if (phoenixMiniAppDialogItems != null) {
                qParam = phoenixMiniAppDialogItems.getQParam();
            } else {
                qParam = null;
            }
            if (!TextUtils.isEmpty(qParam)) {
                phoenixMiniAppDialogItems5 = n1vNRFSd.miniAppDialogData;
                if (phoenixMiniAppDialogItems5 != null) {
                    qParam2 = phoenixMiniAppDialogItems5.getQParam();
                } else {
                    qParam2 = null;
                }
                jSONObject.put("params", qParam2);
            }
            phoenixMiniAppDialogItems2 = n1vNRFSd.miniAppDialogData;
            if (phoenixMiniAppDialogItems2 != null) {
                path = phoenixMiniAppDialogItems2.getPath();
            } else {
                path = null;
            }
            if (!TextUtils.isEmpty(path)) {
                phoenixMiniAppDialogItems4 = n1vNRFSd.miniAppDialogData;
                if (phoenixMiniAppDialogItems4 != null) {
                    path2 = phoenixMiniAppDialogItems4.getPath();
                } else {
                    path2 = null;
                }
                jSONObject.put("path", path2);
            }
            ycaGN.eszJ2B0a(n1vNRFSd.logTag, "sparams json " + jSONObject);
            strQLLw0g = phoenixCommonUtils.qLLw0g(jSONObject);
            ycaGN.eszJ2B0a(n1vNRFSd.logTag, "encodeToString " + strQLLw0g);
            phoenixMiniAppDialogItems3 = n1vNRFSd.miniAppDialogData;
            if (phoenixMiniAppDialogItems3 != null && (deeplink = phoenixMiniAppDialogItems3.getDeeplink()) != null) {
                if (StringsKt.contains$default((CharSequence) deeplink, (CharSequence) "&", false, 2, (Object) null)) {
                    listAsMutableList = TypeIntrinsics.asMutableList(StringsKt.split$default((CharSequence) deeplink, new String[]{"&"}, false, 0, 6, (Object) null));
                    if (listAsMutableList != null) {
                        str = (String) listAsMutableList.get(0);
                    } else {
                        str = null;
                    }
                    if (listAsMutableList != null) {
                        str2 = (String) listAsMutableList.get(1);
                    } else {
                        str2 = null;
                    }
                    ycaGN.eszJ2B0a(n1vNRFSd.logTag, "get " + str);
                    ycaGN.eszJ2B0a(n1vNRFSd.logTag, "get1 " + str2);
                    if (str2 == null && StringsKt.contains$default((CharSequence) str2, (CharSequence) "data=", false, 2, (Object) null)) {
                        t10 = str + "&data=" + strQLLw0g;
                    } else {
                        ycaGN.eszJ2B0a(n1vNRFSd.logTag, "get else " + str);
                        t10 = str;
                    }
                } else if (((Bundle) objectRef2.element).size() <= 0 || !((Bundle) objectRef2.element).isEmpty()) {
                    ycaGN.eszJ2B0a(n1vNRFSd.logTag, "else if");
                    t10 = deeplink + "&data=" + strQLLw0g;
                } else {
                    ycaGN.eszJ2B0a(n1vNRFSd.logTag, "else");
                    t10 = deeplink;
                }
                objectRef.element = t10;
            }
            ycaGN.eszJ2B0a(n1vNRFSd.logTag, "newdeepLink " + objectRef.element);
            return objectRef.element;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef4 = (Ref.ObjectRef) aAnYcst.L$3;
        objectRef3 = (Ref.ObjectRef) aAnYcst.L$2;
        objectRef = (Ref.ObjectRef) aAnYcst.L$1;
        n1vNRFSd = (N1vNRFSd) aAnYcst.L$0;
        ResultKt.throwOnFailure(obj);
        Bundle bundle2 = (Bundle) obj;
        bundle = bundle2;
        if (bundle2 == null) {
            objectRef2 = objectRef4;
            objectRef4 = objectRef2;
            bundle = new Bundle();
        }
        objectRef4.element = bundle;
        objectRef2 = objectRef3;
        ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(n1vNRFSd.logTag, "key-value pair " + objectRef2.element);
        jSONObject = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        PhoenixCommonUtils phoenixCommonUtils2 = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils2.zDWsfFRp((Bundle) objectRef2.element, jSONObject3);
        jSONObject.put("sparams", jSONObject3);
        phoenixMiniAppDialogItems = n1vNRFSd.miniAppDialogData;
        if (phoenixMiniAppDialogItems != null) {
            qParam = phoenixMiniAppDialogItems.getQParam();
        } else {
            qParam = null;
        }
        if (!TextUtils.isEmpty(qParam)) {
            phoenixMiniAppDialogItems5 = n1vNRFSd.miniAppDialogData;
            if (phoenixMiniAppDialogItems5 != null) {
                qParam2 = phoenixMiniAppDialogItems5.getQParam();
            } else {
                qParam2 = null;
            }
            jSONObject.put("params", qParam2);
        }
        phoenixMiniAppDialogItems2 = n1vNRFSd.miniAppDialogData;
        if (phoenixMiniAppDialogItems2 != null) {
            path = phoenixMiniAppDialogItems2.getPath();
        } else {
            path = null;
        }
        if (!TextUtils.isEmpty(path)) {
            phoenixMiniAppDialogItems4 = n1vNRFSd.miniAppDialogData;
            if (phoenixMiniAppDialogItems4 != null) {
                path2 = phoenixMiniAppDialogItems4.getPath();
            } else {
                path2 = null;
            }
            jSONObject.put("path", path2);
        }
        ycaGN.eszJ2B0a(n1vNRFSd.logTag, "sparams json " + jSONObject);
        strQLLw0g = phoenixCommonUtils2.qLLw0g(jSONObject);
        ycaGN.eszJ2B0a(n1vNRFSd.logTag, "encodeToString " + strQLLw0g);
        phoenixMiniAppDialogItems3 = n1vNRFSd.miniAppDialogData;
        if (phoenixMiniAppDialogItems3 != null) {
            if (StringsKt.contains$default((CharSequence) deeplink, (CharSequence) "&", false, 2, (Object) null)) {
                listAsMutableList = TypeIntrinsics.asMutableList(StringsKt.split$default((CharSequence) deeplink, new String[]{"&"}, false, 0, 6, (Object) null));
                if (listAsMutableList != null) {
                    str = (String) listAsMutableList.get(0);
                } else {
                    str = null;
                }
                if (listAsMutableList != null) {
                    str2 = (String) listAsMutableList.get(1);
                } else {
                    str2 = null;
                }
                ycaGN.eszJ2B0a(n1vNRFSd.logTag, "get " + str);
                ycaGN.eszJ2B0a(n1vNRFSd.logTag, "get1 " + str2);
                if (str2 == null) {
                    ycaGN.eszJ2B0a(n1vNRFSd.logTag, "get else " + str);
                    t10 = str;
                } else {
                    ycaGN.eszJ2B0a(n1vNRFSd.logTag, "get else " + str);
                    t10 = str;
                }
            } else if (((Bundle) objectRef2.element).size() <= 0) {
                ycaGN.eszJ2B0a(n1vNRFSd.logTag, "else if");
                t10 = deeplink + "&data=" + strQLLw0g;
            } else {
                ycaGN.eszJ2B0a(n1vNRFSd.logTag, "else if");
                t10 = deeplink + "&data=" + strQLLw0g;
            }
            objectRef.element = t10;
        }
        ycaGN.eszJ2B0a(n1vNRFSd.logTag, "newdeepLink " + objectRef.element);
        return objectRef.element;
    }

    public final void yhZm6(PhoenixMiniAppDialogItems miniAppDialogData, String newDeepLink) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String shortlable = miniAppDialogData != null ? miniAppDialogData.getShortlable() : null;
        String longLable = miniAppDialogData != null ? miniAppDialogData.getLongLable() : null;
        if (TextUtils.isEmpty(null)) {
            shortlable = longLable;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        jSONObject.put("shortLabel", shortlable);
        jSONObject.put("longLabel", longLable);
        jSONObject.put("image", miniAppDialogData != null ? miniAppDialogData.getIcon() : null);
        jSONObject.put("uniqueId", strValueOf);
        jSONObject.put("disabledMessage", "disabled");
        jSONObject.put("deeplink", newDeepLink);
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "add to homescreen " + jSONObject);
        H5Event h5Event = new H5Event("createAppShortcut", SFMiYa.CST_CTA_CALL_ACTION, jSONObject, null, false, 24, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            h5Event.setActivity(activity);
        }
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            phoenixContainerActivityViewModel.invokeBridgeInternally(h5Event);
        }
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }

    public final void zECWbFJ() {
        YcaGN.eszJ2B0a.eszJ2B0a(this.logTag, "invokeRevokeConsentFlow activity : " + getActivity());
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.phoenixContainerActivityViewModel;
        if (phoenixContainerActivityViewModel != null) {
            PhoenixMiniAppDialogItems phoenixMiniAppDialogItems = this.miniAppDialogData;
            phoenixContainerActivityViewModel.getConsentDataForMerchant(new O5Z56VT6(phoenixMiniAppDialogItems != null ? phoenixMiniAppDialogItems.getClientId() : null, null, 2, null));
        }
        Si.MY3jR.aXYSYCVY(getDialog(), getActivity());
    }
}
