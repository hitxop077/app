package net.one97.paytm.home;

import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.paytm.taskpilot.JQAVH;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.homepage.helper.ItX6BnZf;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.paytm.homepage.viewmodel.SharedHomeVM;
import net.one97.paytm.storefront.SFCommunicationListenerImpl;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.factory.SFWidgetFactory;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public static boolean aXYSYCVY;
    public static final HashMap dUI84;
    public static String oZ7qYn;
    public static final int rjljd6i;
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static String eLbhX59K = "alias_name";
    public static String zDWsfFRp = "current_alias_name";
    public static final String ivfTYNl = LNd998w.class.getSimpleName();
    public static final String[] osx7Pl0E = {".landingpage.activity.AJRMainActivity", ".alias_icon_stage1", ".alias_icon_stage2", ".alias_icon_stage3", ".alias_icon_stage4"};

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavhEszJ2B0a = JQAVH.eszJ2B0a.eszJ2B0a(this.$context);
                this.label = 1;
                obj = jqavhEszJ2B0a.rjljd6i("app_icon_update", this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj == null) {
                LNd998w.eszJ2B0a.jAM6dcNA(this.$context);
            } else {
                String unused = LNd998w.ivfTYNl;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class MY3jR extends HashMap {
        public MY3jR(String str, SanitizedResponseModel sanitizedResponseModel) {
            put("event_action", "app_icon_update_rejected");
            put("event_label2", str);
            put("vertical_name", sanitizedResponseModel.getVerticalName());
            put(GAUtil.STOREFRONT_ID, sanitizedResponseModel.getPageId());
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return containsKey((String) obj);
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
            return getEntries();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object get(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        public /* bridge */ Set<Map.Entry<String, Object>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj == null ? true : obj instanceof String) ? obj2 : getOrDefault((String) obj, obj2);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<Object> getValues() {
            return super.values();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Object remove(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<Object> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        public /* bridge */ Object get(String str) {
            return super.get((Object) str);
        }

        public /* bridge */ Object getOrDefault(String str, Object obj) {
            return super.getOrDefault((Object) str, obj);
        }

        public /* bridge */ Object remove(String str) {
            return super.remove((Object) str);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (obj == null ? true : obj instanceof String) {
                return remove((String) obj, obj2);
            }
            return false;
        }

        public /* bridge */ boolean remove(String str, Object obj) {
            return super.remove((Object) str, obj);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(".alias_icon_stage1", "icon_stage1");
        map.put(".alias_icon_stage2", "icon_stage2");
        map.put(".alias_icon_stage3", "icon_stage3");
        map.put(".alias_icon_stage4", "icon_stage4");
        map.put(".landingpage.activity.AJRMainActivity", "default");
        dUI84 = map;
        rjljd6i = 8;
    }

    public static final void c1pvtY(String str, SharedHomeVM sharedHomeVM, Dialog dialog, View view) {
        aXYSYCVY = false;
        LNd998w lNd998w = eszJ2B0a;
        lNd998w.rtsRj(str);
        sharedHomeVM.dQccS3(false);
        dialog.dismiss();
        lNd998w.oZ7qYn("info_popup", "agree");
    }

    public static final void eImdmIyv(SharedHomeVM sharedHomeVM, Dialog dialog, View view) {
        eszJ2B0a.oZ7qYn("info_popup", "disagree");
        sharedHomeVM.dQccS3(false);
        dialog.dismiss();
    }

    public static final void mK94T(SharedHomeVM sharedHomeVM, Dialog dialog, View view) {
        eszJ2B0a.oZ7qYn("info_popup", "dismiss");
        sharedHomeVM.dQccS3(false);
        dialog.dismiss();
    }

    public static /* synthetic */ void rjljd6i(LNd998w lNd998w, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        lNd998w.oZ7qYn(str, str2);
    }

    public final void bsO5Vo(Context context, int i10) {
        try {
            PreferenceManager.getDefaultSharedPreferences(context).edit().putInt("churned_user_app_launch_count", i10).commit();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 int, still in use, count: 1, list:
  (r0v1 int) from 0x000e: IF  (r0v1 int) != (1544803905 int)  -> B:6:0x0010 A[HIDDEN] (LINE:15)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    public final void dUI84(Context context, String str, boolean z10) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            str2 = null;
        } else {
            if (str.hashCode() != 1544803905) {
                switch (str) {
                    case "icon_stage1":
                        str2 = ".alias_icon_stage1";
                        break;
                    case "icon_stage2":
                        str2 = ".alias_icon_stage2";
                        break;
                    case "icon_stage3":
                        str2 = ".alias_icon_stage3";
                        break;
                    case "icon_stage4":
                        str2 = ".alias_icon_stage4";
                        break;
                    default:
                        str2 = null;
                        break;
                }
            } else if (str.equals("default")) {
                str2 = ".landingpage.activity.AJRMainActivity";
            } else {
                str2 = null;
            }
        }
        if (str2 != null) {
            if (z10) {
                wtGiK9b(str2);
            } else {
                nyeBEo(context, str2);
            }
        }
    }

    public final void eTQUrp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(context, null), 3, null);
    }

    public final void fk0tr(String str) {
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        companion.aXYSYCVY().getIsAppInForegroundState();
        aXYSYCVY = true;
        if (companion.aXYSYCVY().getIsAppInForegroundState()) {
            rtsRj(str);
        } else {
            jdF33N(str);
        }
    }

    public final void gA0EO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (mTWLV(".alias_icon_stage1")) {
            int iPIeOLUO0 = GTMLoader.pGHyP().pIeOLUO0("maxChurnLaunchCount", 2);
            int iUTIfLNK0 = uTIfLNK0(context);
            if (iUTIfLNK0 < iPIeOLUO0) {
                bsO5Vo(context, iUTIfLNK0 + 1);
            } else {
                bsO5Vo(context, 1);
                rtsRj(".landingpage.activity.AJRMainActivity");
            }
        }
    }

    public final void ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JQAVH.eszJ2B0a.eszJ2B0a(context).ivfTYNl(p376m7.MY3jR.APP_ICON_UPDATE);
    }

    public final void jAM6dcNA(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        ivfTYNl(activityContext);
        TimeUnit timeUnitYxejkub = yxejkub();
        int iUYRSwDm = uYRSwDm();
        timeUnitYxejkub.name();
        if (iUYRSwDm == 0) {
            return;
        }
        JQAVH.eszJ2B0a.eszJ2B0a(activityContext).osx7Pl0E(p376m7.MY3jR.APP_ICON_UPDATE, p345l7.MY3jR.REPLACE, new p437o7.MY3jR.C2138MY3jR(ChangeAppIconWorkManager.class).eszJ2B0a("app_icon_update").uYRSwDm(new androidx.work.N1vNRFSd.MY3jR().eLbhX59K(true).eszJ2B0a()).mTWLV(iUYRSwDm, timeUnitYxejkub).aXYSYCVY());
    }

    public final void jdF33N(String str) {
        if (mTWLV(str)) {
            return;
        }
        n84TFkA9(str);
    }

    public final boolean mTWLV(String str) {
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        PackageManager packageManager = companion.aXYSYCVY().getPackageManager();
        CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = companion.aXYSYCVY();
        String packageName = companion.aXYSYCVY().getPackageName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(packageName);
        sb2.append(str);
        return packageManager.getComponentEnabledSetting(new ComponentName(cJRJarvisApplicationAXYSYCVY, sb2.toString())) == 1;
    }

    public final void n84TFkA9(String str) {
        try {
            String[] strArr = osx7Pl0E;
            int length = strArr.length;
            int i10 = 0;
            while (true) {
                int i11 = 2;
                if (i10 >= length) {
                    break;
                }
                String str2 = strArr[i10];
                if (Intrinsics.areEqual(str2, str)) {
                    i11 = 1;
                }
                CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
                companion.aXYSYCVY().getPackageManager().setComponentEnabledSetting(new ComponentName(companion.aXYSYCVY(), companion.aXYSYCVY().getPackageName() + str2), i11, 1);
                i10++;
            }
            String str3 = (String) dUI84.get(str);
            if (str3 == null) {
                str3 = "default";
            }
            rjljd6i(this, str3, null, 2, null);
        } catch (Error e10) {
            e10.toString();
            oyaOvpOs();
        } catch (Exception e11) {
            e11.toString();
            oyaOvpOs();
        }
    }

    public final void nyeBEo(Context context, String str) {
        String strQ1ORKN = q1ORKN();
        if (Intrinsics.areEqual(strQ1ORKN, str)) {
            return;
        }
        Intent intent = new Intent("app_icon_consent");
        intent.putExtra(eLbhX59K, str);
        intent.putExtra(zDWsfFRp, strQ1ORKN);
        aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
    }

    public final void oZ7qYn(String str, String str2) {
        HashMap map = new HashMap();
        map.put("event_action", "app_icon_update");
        map.put("vertical_name", "/");
        if (str2 != null) {
            map.put("event_label", str2);
        }
        if (Intrinsics.areEqual(str, "icon_stage1")) {
            str = "churned";
        }
        map.put("event_label2", str);
        if (aXYSYCVY) {
            map.put("event_label3", "push_appicon_update");
            aXYSYCVY = false;
        }
        net.one97.paytm.gtm.LNd998w.xtDvlagA("custom_event", map, CJRJarvisApplication.INSTANCE.aXYSYCVY(), 5, false);
    }

    public final void osx7Pl0E() {
        String str = oZ7qYn;
        if (str != null) {
            eszJ2B0a.jdF33N(str);
            oZ7qYn = null;
        }
    }

    public final void oyaOvpOs() {
        for (String str : osx7Pl0E) {
            CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
            companion.aXYSYCVY().getPackageManager().setComponentEnabledSetting(new ComponentName(companion.aXYSYCVY(), companion.aXYSYCVY().getPackageName() + str), 0, 1);
        }
        String str2 = (String) dUI84.get(".landingpage.activity.AJRMainActivity");
        if (str2 == null) {
            str2 = "default";
        }
        rjljd6i(this, str2, null, 2, null);
    }

    public final String q1ORKN() {
        for (String str : osx7Pl0E) {
            if (eszJ2B0a.mTWLV(str)) {
                return str;
            }
        }
        return ".landingpage.activity.AJRMainActivity";
    }

    public final String qLLw0g() {
        return zDWsfFRp;
    }

    public final boolean rJCQt16(Context context, String str, String str2) throws Throwable {
        ItX6BnZf itX6BnZfYdGaB1bU;
        Intrinsics.checkNotNullParameter(context, "context");
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        HashMap mapFk0tr = jg4Z0Io9.fk0tr();
        if (mapFk0tr.containsKey(-1)) {
            itX6BnZfYdGaB1bU = jg4Z0Io9.ydGaB1bU(-1);
        } else {
            itX6BnZfYdGaB1bU = mapFk0tr.containsKey(0) ? jg4Z0Io9.ydGaB1bU(0) : null;
        }
        if (itX6BnZfYdGaB1bU != null) {
            SFContainer sFContainerUTIfLNK0 = itX6BnZfYdGaB1bU.uTIfLNK0(context, "v2", null);
            if ((sFContainerUTIfLNK0 != null ? sFContainerUTIfLNK0.getPreviousSanitizeModel() : null) != null) {
                SanitizedResponseModel previousSanitizeModel = sFContainerUTIfLNK0.getPreviousSanitizeModel();
                LinkedHashMap<Integer, IWidgetProvider> sfWidgets = previousSanitizeModel != null ? previousSanitizeModel.getSfWidgets() : null;
                if (sfWidgets != null) {
                    Set<Integer> setKeySet = sfWidgets.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    Iterator<T> it2 = setKeySet.iterator();
                    while (it2.hasNext()) {
                        IWidgetProvider orDefault = sfWidgets.getOrDefault((Integer) it2.next(), null);
                        if (orDefault instanceof BaseWidgetProvider) {
                            BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) orDefault;
                            if (SFWidgetFactory.isSFPopupWidget(baseWidgetProvider.getView().getType()) && (str == null || Intrinsics.areEqual(baseWidgetProvider.getView().getStorefrontId(), str))) {
                                SFJsonObject propertiesMap = baseWidgetProvider.getView().getPropertiesMap();
                                if (!(propertiesMap != null ? propertiesMap.getBoolean(SFConstants.OVERRIDE_PDS) : false)) {
                                    new SFCommunicationListenerImpl().sendCustomEventWithMap("custom_event", new MY3jR(str2, previousSanitizeModel), context);
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void rtsRj(String str) {
        oZ7qYn = str;
    }

    public final void sMxPLer(Context context, final String aliasName, String currentAlias, final SharedHomeVM sharedViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aliasName, "aliasName");
        Intrinsics.checkNotNullParameter(currentAlias, "currentAlias");
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing()) {
                final Dialog dialog = new Dialog(context);
                dialog.requestWindowFeature(1);
                dialog.setContentView(R.layout.app_icon_change_dialog_layout);
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                }
                Window window2 = dialog.getWindow();
                int iMTWLV = activity.getResources().getDisplayMetrics().widthPixels - p497q7.Lx1jI.mTWLV(32.0f, context);
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.copyFrom(window2 != null ? window2.getAttributes() : null);
                layoutParams.width = iMTWLV;
                layoutParams.height = -2;
                if (window2 != null) {
                    window2.setAttributes(layoutParams);
                }
                HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to(".alias_icon_stage1", Integer.valueOf(R.mipmap.stage1_icon)), TuplesKt.to(".alias_icon_stage2", Integer.valueOf(R.mipmap.ic_launcher)), TuplesKt.to(".alias_icon_stage3", Integer.valueOf(R.mipmap.stage3_icon)), TuplesKt.to(".alias_icon_stage4", Integer.valueOf(R.mipmap.stage4_icon)), TuplesKt.to(".landingpage.activity.AJRMainActivity", Integer.valueOf(R.mipmap.ic_launcher)));
                dialog.setCancelable(true);
                View viewFindViewById = dialog.findViewById(R.id.title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextView textView = (TextView) viewFindViewById;
                View viewFindViewById2 = dialog.findViewById(R.id.subtitle);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                TextView textView2 = (TextView) viewFindViewById2;
                View viewFindViewById3 = dialog.findViewById(R.id.close_button);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById3;
                View viewFindViewById4 = dialog.findViewById(R.id.app_icon_from);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                ImageView imageView2 = (ImageView) viewFindViewById4;
                View viewFindViewById5 = dialog.findViewById(R.id.app_icon_to);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                ImageView imageView3 = (ImageView) viewFindViewById5;
                View viewFindViewById6 = dialog.findViewById(R.id.arrow);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                ImageView imageView4 = (ImageView) viewFindViewById6;
                View viewFindViewById7 = dialog.findViewById(R.id.app_icon_popup_cl);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                Integer num = (Integer) mapHashMapOf.get(currentAlias);
                imageView2.setImageResource(num != null ? num.intValue() : R.mipmap.ic_launcher);
                Integer num2 = (Integer) mapHashMapOf.get(aliasName);
                imageView3.setImageResource(num2 != null ? num2.intValue() : R.mipmap.ic_launcher);
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.text_neutral_strong));
                textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.text_neutral_strong));
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.text_neutral_strong));
                Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
                imageView4.setImageTintList(colorStateListValueOf);
                TextView textView3 = (TextView) dialog.findViewById(R.id.update_button);
                if (textView3 != null) {
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.MY3jR
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            LNd998w.c1pvtY(aliasName, sharedViewModel, dialog, view);
                        }
                    });
                }
                View viewFindViewById8 = dialog.findViewById(R.id.later_button);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
                ((TextView) viewFindViewById8).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.AAnYcst
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LNd998w.eImdmIyv(sharedViewModel, dialog, view);
                    }
                });
                imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.home.RFQ3AA8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LNd998w.mK94T(sharedViewModel, dialog, view);
                    }
                });
                rjljd6i(this, "info_popup", null, 2, null);
                sharedViewModel.dQccS3(true);
                dialog.show();
            }
        }
    }

    public final int uTIfLNK0(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getInt("churned_user_app_launch_count", 1);
        } catch (Exception e10) {
            e10.getMessage();
            return 0;
        }
    }

    public final int uYRSwDm() {
        try {
            return GTMLoader.pGHyP().pIeOLUO0("appIconChangeTP", 0);
        } catch (Error e10) {
            e10.toString();
            return 30;
        } catch (Exception e11) {
            e11.toString();
            return 30;
        }
    }

    public final void wtGiK9b(String str) {
        if (Intrinsics.areEqual(q1ORKN(), str)) {
            return;
        }
        fk0tr(str);
    }

    public final TimeUnit yxejkub() {
        try {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("appIconChangeTU", "day");
            Intrinsics.checkNotNull(strKHUok5hr);
            String lowerCase = strKHUok5hr.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1074026988) {
                if (iHashCode != -906279820) {
                    if (iHashCode == 3208676 && lowerCase.equals("hour")) {
                        return TimeUnit.HOURS;
                    }
                } else if (lowerCase.equals("second")) {
                    return TimeUnit.SECONDS;
                }
            } else if (lowerCase.equals("minute")) {
                return TimeUnit.MINUTES;
            }
            return TimeUnit.DAYS;
        } catch (Error e10) {
            e10.toString();
            return TimeUnit.DAYS;
        } catch (Exception e11) {
            e11.toString();
            return TimeUnit.DAYS;
        }
    }

    public final void z3luKc(String actionableAliasName) {
        Intrinsics.checkNotNullParameter(actionableAliasName, "actionableAliasName");
        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
        companion.aXYSYCVY().getIsAppInForegroundState();
        aXYSYCVY = false;
        if (companion.aXYSYCVY().getIsAppInForegroundState()) {
            return;
        }
        jdF33N(actionableAliasName);
    }

    public final String zPJpxWz() {
        return eLbhX59K;
    }
}
