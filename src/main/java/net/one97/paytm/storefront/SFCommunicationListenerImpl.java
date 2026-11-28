package net.one97.paytm.storefront;

import Zm.CJRAppShortcut;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.VaiTyLF;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.callback.ContactWithMultipleQueryCallback;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.model.ProfileWithMultipleQueryData;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.dynamic.module.cashback.SFCBOVHProvider;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.moneytransfer.MoneyTransferSFImplProvider;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.view.custom.IulfvIP;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.CpUzy;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.YcaGN;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IFragmentProvider;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.cart.CJRCart;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.wishlist.WishListProduct;
import net.one97.storefront.network.SFNetworkService;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.LevelUpUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheManager;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.fragment.SFBaseFragment;
import net.one97.storefront.view.fragment.SFFragment;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.factory.NonUIDataWidgetFactory;
import org.json.JSONArray;
import org.json.JSONObject;
import p497q7.BgOcqi;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SFCommunicationListenerImpl implements ISFCommunicationListener, VaiTyLF {
    public static ArrayList ca3iT;
    public final String njNibPNp = "paytmmp://";
    public final String vo5p9AUA = p497q7.SFMiYa.DEEPLINK_APPEND_URL;
    public PNhZ1c gmzPK = new PNhZ1c();
    public final String zYD7SXW6 = "LOYALTY_TIER";
    public final String xINpNt2d = "home_metadata";
    public final String fdmP9GD = "cashback_metadata";
    public final String vskcqLTQ = "cb_segment";
    public final String pz7TsV = "pts_segment";
    public final String dNE3s = "paytmmp://referral?tag=referral_all&flow=invite&verticalName=CBO&utm_source=CBO&contact=";
    public Runnable i2VlO = null;
    public int zigsCJW = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends HashMap {
        public AAnYcst() {
            put("user_qr_details", new net.one97.paytm.storefront.XbU7b());
            put(SFConstants.CASHBACK_SCRATCH_CARD_SUPPORT, new SFCBOVHProvider());
            put("user_profile_details", new net.one97.paytm.storefront.XbU7b());
            put(SFConstants.CASHBACK_GMV_STREAK_WIDGET, new Ap.XR9Xco());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class GU39Hcg implements IVerticalCallbackListener {
        public final /* synthetic */ IVerticalCallbackListener aXYSYCVY;
        public final /* synthetic */ View eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends ArrayList {
            public MY3jR() {
                add(GU39Hcg.this.eszJ2B0a);
            }
        }

        public GU39Hcg(View view, IVerticalCallbackListener iVerticalCallbackListener) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = iVerticalCallbackListener;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            if (this.eszJ2B0a != null) {
                int i10 = 0;
                while (true) {
                    if (i10 >= list.size()) {
                        i10 = -1;
                        break;
                    } else if (!LevelUpUtils.INSTANCE.isComplete((Item) list.get(i10))) {
                        break;
                    } else {
                        i10++;
                    }
                }
                LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
                levelUpUtils.print("firstIncompleteItemPosition == " + i10);
                levelUpUtils.setCurrentItemPosition(this.eszJ2B0a, i10);
                this.eszJ2B0a.setItems(list);
            }
            this.aXYSYCVY.onSuccess(new MY3jR());
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel sFVerticalErrorModel) {
            this.aXYSYCVY.onError(new SFVerticalErrorModel());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class LNd998w implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ VaiTyLF njNibPNp;
        public final /* synthetic */ IVerticalCallbackListener vo5p9AUA;

        public LNd998w(VaiTyLF vaiTyLF, IVerticalCallbackListener iVerticalCallbackListener, Context context) {
            this.njNibPNp = vaiTyLF;
            this.vo5p9AUA = iVerticalCallbackListener;
            this.gmzPK = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            new net.one97.paytm.vipcashback.helper.H8UuVVi().z3luKc(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements IVerticalCallbackListener {
        public final /* synthetic */ boolean[] aXYSYCVY;
        public final /* synthetic */ Runnable eLbhX59K;
        public final /* synthetic */ Object[] eszJ2B0a;

        public MY3jR(Object[] objArr, boolean[] zArr, Runnable runnable) {
            this.eszJ2B0a = objArr;
            this.aXYSYCVY = zArr;
            this.eLbhX59K = runnable;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            this.eszJ2B0a[0] = list;
            this.aXYSYCVY[0] = true;
            this.eLbhX59K.run();
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel sFVerticalErrorModel) {
            this.aXYSYCVY[0] = true;
            this.eLbhX59K.run();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class N1vNRFSd implements IVerticalCallbackListener {
        public final /* synthetic */ ArrayList[] aXYSYCVY;
        public final /* synthetic */ HashMap eLbhX59K;
        public final /* synthetic */ SFVerticalDataModel eszJ2B0a;
        public final /* synthetic */ IVerticalCallbackListener zDWsfFRp;

        public N1vNRFSd(SFVerticalDataModel sFVerticalDataModel, ArrayList[] arrayListArr, HashMap map, IVerticalCallbackListener iVerticalCallbackListener) {
            this.eszJ2B0a = sFVerticalDataModel;
            this.aXYSYCVY = arrayListArr;
            this.eLbhX59K = map;
            this.zDWsfFRp = iVerticalCallbackListener;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            SFCommunicationListenerImpl.this.oqgjooY(list, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel sFVerticalErrorModel) {
            SFCommunicationListenerImpl.this.d3penA(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ IVerticalCallbackListener gmzPK;
        public final /* synthetic */ SFVerticalDataModel njNibPNp;
        public final /* synthetic */ VaiTyLF vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        public RFQ3AA8(SFVerticalDataModel sFVerticalDataModel, VaiTyLF vaiTyLF, IVerticalCallbackListener iVerticalCallbackListener, Context context) {
            this.njNibPNp = sFVerticalDataModel;
            this.vo5p9AUA = vaiTyLF;
            this.gmzPK = iVerticalCallbackListener;
            this.zYD7SXW6 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            SFVerticalDataModel sFVerticalDataModel = this.njNibPNp;
            new net.one97.paytm.vipcashback.helper.H8UuVVi().c1pvtY(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, (sFVerticalDataModel == null || sFVerticalDataModel.getVerticalProperties() == null) ? "" : this.njNibPNp.getVerticalProperties().toString());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class W7Cnq5 implements IVerticalCallbackListener {
        public final /* synthetic */ List aXYSYCVY;
        public final /* synthetic */ IVerticalCallbackListener eLbhX59K;
        public final /* synthetic */ View eszJ2B0a;

        public W7Cnq5(View view, List list, IVerticalCallbackListener iVerticalCallbackListener) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = list;
            this.eLbhX59K = iVerticalCallbackListener;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            View view = this.eszJ2B0a;
            if (view == null) {
                this.eLbhX59K.onError(new SFVerticalErrorModel());
                return;
            }
            for (Item item : view.mItems) {
                item.getmName();
                item.getTag();
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Item item2 = (Item) it2.next();
                item2.getmName();
                item2.getTag();
            }
            this.eszJ2B0a.mItems = list;
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                Item item3 = (Item) it3.next();
                item3.getmName();
                item3.getTag();
            }
            SFCommunicationListenerImpl.this.wZvYQ(this.aXYSYCVY, this.eszJ2B0a, this.eLbhX59K);
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel sFVerticalErrorModel) {
            this.eLbhX59K.onError(new SFVerticalErrorModel());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class XbU7b implements IVerticalCallbackListener {
        public final /* synthetic */ List aXYSYCVY;
        public final /* synthetic */ IVerticalCallbackListener eLbhX59K;
        public final /* synthetic */ View eszJ2B0a;

        public XbU7b(View view, List list, IVerticalCallbackListener iVerticalCallbackListener) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = list;
            this.eLbhX59K = iVerticalCallbackListener;
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            View view = this.eszJ2B0a;
            if (view == null) {
                this.eLbhX59K.onError(new SFVerticalErrorModel());
            } else {
                view.mItems = list;
                SFCommunicationListenerImpl.this.wZvYQ(this.aXYSYCVY, view, this.eLbhX59K);
            }
        }

        @Override // net.one97.storefront.listeners.IVerticalCallbackListener
        public void onError(SFVerticalErrorModel sFVerticalErrorModel) {
            this.eLbhX59K.onError(new SFVerticalErrorModel());
        }
    }

    public static /* synthetic */ Unit aXYSYCVY(IVerticalCallbackListener iVerticalCallbackListener, SfUPILiteUtils sfUPILiteUtils, ArrayList arrayList, JSONObject jSONObject, Context context, String str, String str2) {
        iVerticalCallbackListener.onSuccess(sfUPILiteUtils.rtsRj(arrayList, jSONObject, str2, context, str));
        return null;
    }

    public static CJRAppShortcut mK94T(Item item) {
        String string = "unique_gold_coin_key" + item.getmId();
        if (item.getCustomProperties() != null && item.getCustomProperties().containsKey("activityKey") && !TextUtils.isEmpty(item.getCustomProperties().getString("activityKey"))) {
            string = item.getCustomProperties().getString("activityKey");
        }
        return new CJRAppShortcut(string, item.getmName(), item.getmTag(), item.getMUrl(), null);
    }

    public static /* synthetic */ void osx7Pl0E(final Context context, final int i10, IVerticalCallbackListener iVerticalCallbackListener) {
        try {
            List list = (List) kotlinx.coroutines.HicDZW.ivfTYNl(Q5YIo.aXYSYCVY(), new Function2() { // from class: net.one97.paytm.storefront.H8UuVVi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PDDeeplinkHandler.eszJ2B0a.rjljd6i(context, "home", i10, (Continuation) obj2);
                }
            });
            list.toString();
            iVerticalCallbackListener.onSuccess(net.one97.paytm.home.W7Cnq5.eszJ2B0a.aXYSYCVY(list));
        } catch (Exception e10) {
            e10.getMessage();
            iVerticalCallbackListener.onError(new SFVerticalErrorModel());
        }
    }

    private static void qCP0O() {
        aedbszp.MY3jR.aXYSYCVY(SFArtifact.getInstance().getContext()).zDWsfFRp(new Intent(SFConstants.ACTION_UPDATE_ACTIVE_ORDER));
    }

    public static void sVizei(ArrayList arrayList) {
        ca3iT = arrayList;
    }

    public static String z3luKc(Context context) {
        String strBsO5Vo = CPitRVD.eszJ2B0a(context.getApplicationContext()).bsO5Vo("sso_token=", "", false);
        if (strBsO5Vo.equals("") || !p497q7.LNd998w.iQPti(context)) {
            return null;
        }
        return strBsO5Vo;
    }

    public static /* synthetic */ Unit zDWsfFRp(Object[] objArr, boolean[] zArr, Runnable runnable, String str) {
        objArr[1] = str;
        zArr[1] = true;
        runnable.run();
        return null;
    }

    public final void aNB31q(SFVerticalDataModel sFVerticalDataModel, ArrayList[] arrayListArr, boolean[] zArr, Object[] objArr, Runnable runnable, IVerticalCallbackListener iVerticalCallbackListener) {
        if (!(sFVerticalDataModel.getVerticalData() instanceof JSONObject) || !(sFVerticalDataModel.getDestinationItemList() instanceof List)) {
            f4bPf(sFVerticalDataModel, arrayListArr, zArr, objArr, runnable, iVerticalCallbackListener);
            return;
        }
        JSONObject jSONObject = (JSONObject) sFVerticalDataModel.getVerticalData();
        if (p497q7.SFMiYa.PARAM_TYPE_OBJECT.equalsIgnoreCase(sFVerticalDataModel.getDataType())) {
            myMyVU(jSONObject, zArr, objArr, runnable);
        } else {
            iVerticalCallbackListener.onSuccess(new SfUPILiteUtils().zPJpxWz(arrayListArr[0]));
        }
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void addEventToQueue(Context context, List list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        net.one97.paytm.gtm.LNd998w.fxjjp3L(context, new ArrayList(list), "/", str);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void addToWishList(Context context, SFNetworkService.Callback callback, String str, String str2, String str3) {
        p594te.MY3jR.eszJ2B0a(context, callback, str, str2, str3);
    }

    public final int akPTh9t(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            return Integer.parseInt(str.trim());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String appendDefaultParams(Context context, String str) {
        return GMtmhHQ.eszJ2B0a(str + p497q7.Bv3FS.eLbhX59K(context, false) + "&resolution=" + p497q7.LNd998w.zDWsfFRp(context) + "&quality=high&client=mall-app");
    }

    public final void baBvqf(Item item) {
        if ("homepage".equalsIgnoreCase(item.getUrlType())) {
            item.setUrlType("homepage_secondary");
        }
    }

    public final void bsO5Vo(ArrayList arrayList, List list, String str, View view) {
        String str2 = (view == null || view.getViewLayout() == null || !view.getViewLayout().containsKey("name_text_color")) ? null : (String) view.getViewLayout().get("name_text_color");
        String string = view != null ? view.getPropertiesMap().getString("refer_deeplink") : "";
        if (StringUtils.isEmpty(string)) {
            string = "paytmmp://referral?tag=referral_all&flow=invite&verticalName=CBO&utm_source=CBO&contact=";
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ContactModel contactModel = (ContactModel) it2.next();
            Item item = new Item();
            item.setmName(contactModel.getName());
            item.setmTitle(contactModel.getPhone());
            item.setmImageUrl(contactModel.getPhotoUri());
            item.setmGaCategory("Contacts");
            item.setmSource("coms");
            item.setmId(contactModel.getSanitisedNumber());
            item.setUrl(nyeBEo(string, contactModel));
            item.setImageBgColor(contactModel.getNameBgColor());
            item.setNameIntial(contactModel.getInitials().replace("#", "").toUpperCase());
            if (str2 != null) {
                item.setSubTitleColor(str2);
            }
            arrayList.add(item);
        }
    }

    public final ArrayList c1pvtY(Context context, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        String str = p740yc.RFQ3AA8.aXYSYCVY().aXYSYCVY(context) ? p740yc.RFQ3AA8.aXYSYCVY().bsO5Vo() ? "deactivate" : "activate" : "setAppLock";
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                String tag = ((Item) arrayList.get(i10)).getTag();
                if (tag == null) {
                    arrayList2.add((Item) arrayList.get(i10));
                } else if (tag.equalsIgnoreCase(str)) {
                    arrayList2.add((Item) arrayList.get(i10));
                }
            }
        }
        arrayList2.size();
        return arrayList2;
    }

    public final void ceTXybVl(SFVerticalDataModel sFVerticalDataModel, Map map, ArrayList[] arrayListArr, boolean[] zArr, Object[] objArr, Runnable runnable, Context context) {
        if (sFVerticalDataModel.getOriginalView().getPropertiesMap().containsKey(SFConstants.CB_METHOD) && sFVerticalDataModel.getOriginalView().getPropertiesMap().getString(SFConstants.CB_METHOD).equalsIgnoreCase(SFConstants.CB_POINT)) {
            getVerticalSFItems(sFVerticalDataModel.getOriginalView().getPropertiesMap().getString(SFConstants.CB_METHOD), new SFVerticalDataModel(sFVerticalDataModel.getVerticalData(), sFVerticalDataModel.getDataType(), arrayListArr[0], sFVerticalDataModel.getVerticalProperties(), sFVerticalDataModel.getOriginalView()), map, new MY3jR(objArr, zArr, runnable), context);
        } else {
            zArr[0] = true;
            runnable.run();
        }
    }

    public final HashMap cn2fu(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null) {
                try {
                    if (entry.getValue() instanceof Serializable) {
                        map2.put((String) entry.getKey(), (Serializable) entry.getValue());
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
        return map2;
    }

    public final void d3penA(SFVerticalDataModel sFVerticalDataModel, ArrayList[] arrayListArr, HashMap map, IVerticalCallbackListener iVerticalCallbackListener) {
        Objects.toString(SFCacheUtils.INSTANCE.getVerticalData("PAYTM_FIRST_COINS"));
        Objects.toString(sFVerticalDataModel.getOriginalView().getStateMap().get("cb_rendered"));
        htsFy(sFVerticalDataModel, arrayListArr, map, iVerticalCallbackListener, false);
    }

    /* JADX INFO: renamed from: dhljW, reason: merged with bridge method [inline-methods] */
    public final void bzHsCEa(boolean[] zArr, Object[] objArr, ArrayList[] arrayListArr, JSONObject jSONObject, SfUPILiteUtils sfUPILiteUtils, IVerticalCallbackListener iVerticalCallbackListener, Context context, String str) {
        if (zArr[0]) {
            if (zArr[1]) {
                List list = (List) objArr[0];
                if (list != null && !list.isEmpty()) {
                    arrayListArr[0] = (ArrayList) list;
                }
                Object obj = objArr[1];
                Object obj2 = objArr[2];
                boolean z10 = obj2 != null && ((Boolean) obj2).booleanValue();
                Object obj3 = objArr[3];
                boolean z11 = obj3 != null && ((Boolean) obj3).booleanValue();
                Object obj4 = objArr[4];
                boolean z12 = obj4 != null && ((Boolean) obj4).booleanValue();
                if (z11) {
                    iVerticalCallbackListener.onSuccess(sfUPILiteUtils.osx7Pl0E(arrayListArr[0], sfUPILiteUtils.uTIfLNK0(jSONObject), str));
                    return;
                }
                if (z10) {
                    iVerticalCallbackListener.onSuccess(sfUPILiteUtils.rtsRj(arrayListArr[0], jSONObject, null, context, str));
                } else if (z12) {
                    new SfUPILiteUtils().sMxPLer(iVerticalCallbackListener, arrayListArr[0], str);
                } else {
                    iVerticalCallbackListener.onSuccess(sfUPILiteUtils.rtsRj(arrayListArr[0], jSONObject, obj != null ? obj.toString() : null, context, str));
                }
            }
        }
    }

    public final void eImdmIyv(final Context context, final Item item) {
        final D7.RFQ3AA8 rfq3aa8ZDWsfFRp = D7.RFQ3AA8.rjljd6i.zDWsfFRp(new D7.HicDZW(new D7.GU39Hcg("deepLink", "home"), D7.JQAVH.eszJ2B0a.eszJ2B0a(context)));
        rfq3aa8ZDWsfFRp.uTIfLNK0("deepLink_home");
        rfq3aa8ZDWsfFRp.aXYSYCVY("item_id", item.getmId());
        rfq3aa8ZDWsfFRp.aXYSYCVY("sf_id", item.getStorefrontId());
        rfq3aa8ZDWsfFRp.aXYSYCVY("item_url", item.getMUrl());
        if (item.getUrlType() != null && item.getUrlType().equalsIgnoreCase("embed") && TextUtils.isEmpty(item.getMUrl())) {
            rfq3aa8ZDWsfFRp.eszJ2B0a(true);
            return;
        }
        if ((context instanceof AJRMainActivity) && p497q7.SFMiYa.URL_TYPE_WALLET_PAY.equalsIgnoreCase(item.getUrlType())) {
            ((AJRMainActivity) context).bbm3Ae8Q();
            CpUzy.eszJ2B0a.eLbhX59K(context);
        }
        final Gson mGson = SFGsonUtils.INSTANCE.getMGson();
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: net.one97.paytm.storefront.Jg4Z0Io9
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.rrOpSI(mGson, item, context, rfq3aa8ZDWsfFRp);
            }
        });
    }

    public final HashMap eTQUrp(SFVerticalDataModel sFVerticalDataModel, SFJsonObject sFJsonObject) {
        HashMap map = new HashMap();
        if ((!Bv3FS.eszJ2B0a.eszJ2B0a(sFJsonObject) || sFVerticalDataModel.getOriginalView().getPageMeta().get("cashback_points") == null) && sFVerticalDataModel.getOriginalView().getStateMap().get("cb_rendered") == null) {
            map.put("PAYTM_FIRST_COINS", "");
            map.put("PAYTM_GOLD_COINS", "");
        } else {
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            Object verticalData = companion.getVerticalData("PAYTM_FIRST_COINS");
            Object verticalData2 = companion.getVerticalData("PAYTM_GOLD_COINS");
            map.put("PAYTM_FIRST_COINS", verticalData != null ? (String) verticalData : "");
            map.put("PAYTM_GOLD_COINS", verticalData2 != null ? (String) verticalData2 : "");
            Objects.toString(verticalData);
            Objects.toString(verticalData2);
        }
        map.toString();
        return map;
    }

    public boolean egsKh(String str) {
        return SFUtils.INSTANCE.parseObjectToBoolean(SFCacheUtils.INSTANCE.getVerticalData(str));
    }

    public final void f4bPf(SFVerticalDataModel sFVerticalDataModel, ArrayList[] arrayListArr, boolean[] zArr, Object[] objArr, Runnable runnable, IVerticalCallbackListener iVerticalCallbackListener) {
        if (!(sFVerticalDataModel.getDestinationItemList() instanceof List)) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel());
            return;
        }
        zArr[1] = true;
        objArr[4] = Boolean.TRUE;
        runnable.run();
    }

    public final void fIz14cTt(final String str, SFVerticalDataModel sFVerticalDataModel, Map map, final IVerticalCallbackListener iVerticalCallbackListener, final Context context) {
        Objects.toString(sFVerticalDataModel.getOriginalView().getPageMeta());
        sFVerticalDataModel.getOriginalView().isCacheResponse();
        final ArrayList[] arrayListArr = {(ArrayList) sFVerticalDataModel.getDestinationItemList()};
        final SfUPILiteUtils sfUPILiteUtils = new SfUPILiteUtils();
        final JSONObject jSONObjectJdF33N = jdF33N(sFVerticalDataModel.getOriginalView().getPageMeta());
        Objects.toString(jSONObjectJdF33N);
        sFVerticalDataModel.getOriginalView().isCacheResponse();
        final boolean[] zArr = new boolean[2];
        final Object[] objArr = new Object[5];
        Runnable runnable = new Runnable() { // from class: net.one97.paytm.storefront.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.bzHsCEa(zArr, objArr, arrayListArr, jSONObjectJdF33N, sfUPILiteUtils, iVerticalCallbackListener, context, str);
            }
        };
        ceTXybVl(sFVerticalDataModel, map, arrayListArr, zArr, objArr, runnable, context);
        aNB31q(sFVerticalDataModel, arrayListArr, zArr, objArr, runnable, iVerticalCallbackListener);
    }

    public final ArrayList fk0tr(View view, Context context) {
        if (view != null) {
            String strPXVfQS = pXVfQS(context);
            if (strPXVfQS != null) {
                try {
                    if (!strPXVfQS.isEmpty()) {
                        return new RNKsLmd().ivfTYNl(strPXVfQS, view);
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return (ArrayList) view.mItems;
        }
        return (ArrayList) view.mItems;
    }

    public final int gA0EO(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            e10.getMessage();
            return 0;
        }
    }

    public final /* synthetic */ void gOqrBax(Context context, CJRHomePageItem cJRHomePageItem, Item item, String str, Bundle bundle, net.one97.paytm.deeplink.JmXmcSi jmXmcSi, CJRCommonNetworkCall.VerticalId verticalId) {
        String simpleName;
        LogUtils.d("HomeSFDeeplinkResultHandlerTest", "SFCommunicationListener ::: onResult status == " + jmXmcSi);
        if (context != null) {
            try {
                simpleName = context.getClass().getSimpleName();
            } catch (Exception e10) {
                e10.getMessage();
                return;
            }
        } else {
            simpleName = null;
        }
        jNLC3lHE("handle_other_deeplink", simpleName, cJRHomePageItem != null ? cJRHomePageItem.getItemID() : null, item != null ? item.getParentId() : null, item != null ? item.getStorefrontId() : null, cJRHomePageItem != null ? cJRHomePageItem.getURLType() : null, str, bundle, jmXmcSi, verticalId);
    }

    public final void gbFHS2(View view) {
        if (view == null || view.getItems() == null || view.getItems().size() <= 0) {
            return;
        }
        HashMap map = new HashMap();
        Context context = SFArtifact.getInstance().getContext();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("event_category", view.getmViewTag());
        map.put("event_action", "app_data_config_deeplink");
        map.put("view_id", view.getId());
        if (view.getItems().get(0) != null) {
            map.put("item_id", view.getItems().get(0).getmId());
            map.put("event_label", view.getItems().get(0).getMUrl());
        }
        map.put("vertical_name", view.getVerticalName());
        map.toString();
        sendCustomEventWithMap("custom_event", map, context);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public ArrayList getActiveOrderCache() {
        return ca3iT;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getAppName() {
        return "paytm";
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getAppVersion() {
        return "10.86.13";
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getAuthorizationValue(Context context) {
        return super.getAuthorizationValue(context);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public Context getBaseContext(Context context) {
        return p563se.W7Cnq5.osx7Pl0E(context);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getBuildType() {
        return "release";
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public HomeResponse getBundleResponse(Context context) {
        return new net.one97.paytm.homepage.utils.Lx1jI(-1, "", "").egsKh(context, "home_page_items.json");
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getCartId() {
        return O0DWnU.eLbhX59K(CJRJarvisApplication.getAppContext());
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getChannel() {
        return "MP-ANDROID";
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getChildSiteId() {
        return "1";
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getClient() {
        return "androidapp";
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getClientRequestID() {
        String strBsO5Vo = CPitRVD.eszJ2B0a(SFArtifact.getInstance().getContext()).bsO5Vo(SFConstants.ADSSDKREQUESTID, "", false);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean getDarkModeValue(Context context) {
        return net.one97.paytm.utils.Qq2TyU2J.eszJ2B0a.eLbhX59K(context);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getDefaultParams(Context context, String str) {
        return p497q7.LNd998w.eszJ2B0a(context, str);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getGAId(Context context) {
        return p497q7.LNd998w.oZ7qYn(context);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean getGTMBoolean(String str, boolean z10) {
        return GTMLoader.pGHyP().mK94T(str, z10);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public int getGTMInt(String str, int i10) {
        return GTMLoader.pGHyP().pIeOLUO0(str, i10);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public long getGTMLong(String str, long j10) {
        return GTMLoader.pGHyP().r5PETn(str, j10);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getGTMUrl(String str) {
        return GTMLoader.pGHyP().kHUok5hr(str, "");
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public HashMap getGlobalCustomWidgetRegistryMap() {
        return new AAnYcst();
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public Fragment getH5Fragment(Context context, Item item) {
        String mUrl = !TextUtils.isEmpty(item.getMUrl()) ? item.getMUrl() : item.getUrl();
        if (TextUtils.isEmpty(mUrl)) {
            return null;
        }
        if (item.getCustomProperties() != null && item.getCustomProperties().containsKey("aid") && TextUtils.isEmpty(item.getCustomProperties().getString("aid"))) {
            return null;
        }
        String string = item.getCustomProperties().getString("aid");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String itemType = item.getItemType();
        if (TextUtils.isEmpty(itemType)) {
            return null;
        }
        net.one97.paytm.phoenix.containerBuilder.RFQ3AA8 rfq3aa8Q1ORKN = UjGBKKw.qLLw0g().q1ORKN();
        if ("deeplink".equalsIgnoreCase(itemType.trim())) {
            return rfq3aa8Q1ORKN.eszJ2B0a(new net.one97.paytm.phoenix.containerBuilder.LNd998w(new net.one97.paytm.phoenix.containerBuilder.AAnYcst.C1825AAnYcst(mUrl, string)));
        }
        if ("url".equalsIgnoreCase(itemType.trim())) {
            return rfq3aa8Q1ORKN.eszJ2B0a(new net.one97.paytm.phoenix.containerBuilder.LNd998w(new net.one97.paytm.phoenix.containerBuilder.AAnYcst.MY3jR(string, mUrl)));
        }
        return null;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getHostScheme() {
        return p745yi.MY3jR.zDWsfFRp();
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public int getLangId(Context context) {
        Integer num;
        String strELbhX59K = BgOcqi.eLbhX59K(context);
        if (strELbhX59K == null || (num = p497q7.SFMiYa.LANGUAGE_MAP_ID.get(strELbhX59K)) == null) {
            return 0;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return 1;
        }
        return iIntValue;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getMoreUrl(Context context) {
        return GTMLoader.pGHyP().mO2eijT(SFConstants.KEY_CATEGORY_V2_URL);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public int getOSVersion() {
        return p497q7.Lx1jI.wzitIAJ8();
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public long getPaytmTrueTime() {
        return (p480pl.MY3jR.oZ7qYn() && CPitRVD.eszJ2B0a(SFArtifact.getInstance().getContext()).qLLw0g("disable_paytm_true_time", false, false)) ? System.currentTimeMillis() : ZQB7k.eszJ2B0a.ivfTYNl();
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public ArrayList getRecentlyViewedItems() {
        try {
            return (ArrayList) new Gson().fromJson(p594te.MY3jR.uTIfLNK0(), new TypeToken<List<Item>>() { // from class: net.one97.paytm.storefront.SFCommunicationListenerImpl.10
            }.getType());
        } catch (JsonSyntaxException e10) {
            e10.getMessage();
            return new ArrayList();
        }
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getSSOToken(Context context) {
        return z3luKc(context);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public Class getSearchActivity() {
        return p594te.MY3jR.uYRSwDm();
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getSiteId() {
        return "1";
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public IFragmentProvider getSliderFragmentProvider(String str) {
        if (str == null || str.equalsIgnoreCase("default")) {
            return new IFragmentProvider() { // from class: net.one97.paytm.storefront.VVpVRy
                @Override // net.one97.storefront.listeners.IFragmentProvider
                public final SFBaseFragment getSFFragment() {
                    return new SFFragment();
                }
            };
        }
        if (str.equalsIgnoreCase("receive_money_action_sheet_tag")) {
            return new IFragmentProvider() { // from class: net.one97.paytm.storefront.VI3TfJlk
                @Override // net.one97.storefront.listeners.IFragmentProvider
                public final SFBaseFragment getSFFragment() {
                    return new com.paytm.android.receivemoney.fragment.GU39Hcg();
                }
            };
        }
        if (str.equalsIgnoreCase(PostPaymentConstants.SF_PPS_MENU_FRAGMENT_TAG)) {
            return new IFragmentProvider() { // from class: net.one97.paytm.storefront.Gyx10a
                @Override // net.one97.storefront.listeners.IFragmentProvider
                public final SFBaseFragment getSFFragment() {
                    return new IulfvIP();
                }
            };
        }
        return null;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean getToggleValue(Context context, String str) {
        if (SFConstants.DARK_MODE_TOGGLE.equalsIgnoreCase(str)) {
            return net.one97.paytm.utils.Qq2TyU2J.eszJ2B0a.eLbhX59K(context);
        }
        return false;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getURL(String str, String str2) {
        return p594te.MY3jR.jAM6dcNA(str, str2);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String getUserId(Context context) {
        return p497q7.LNd998w.gOqrBax(context);
    }

    @Override // net.one97.storefront.listeners.IVerticalDataListener
    public String getUserStageFromPreference(Context context) {
        B6.LNd998w.MY3jR mY3jR = B6.LNd998w.zPJpxWz;
        String strBsO5Vo = CPitRVD.eszJ2B0a(context).bsO5Vo(SFConstants.USER_STAGE, "", false);
        if (strBsO5Vo == null || com.paytm.network.MY3jR.eszJ2B0a(strBsO5Vo)) {
            return null;
        }
        return strBsO5Vo;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public Object getUserTier(Context context) {
        Map mapYiLiUsMh = p497q7.LNd998w.yiLiUsMh(SFArtifact.getInstance().getContext(), "LOYALTY_TIER");
        if (mapYiLiUsMh != null) {
            mapYiLiUsMh.toString();
            if (mapYiLiUsMh.containsKey("LOYALTY_TIER")) {
                try {
                    return Integer.valueOf(Integer.parseInt((String) mapYiLiUsMh.get("LOYALTY_TIER")));
                } catch (Exception e10) {
                    e10.getLocalizedMessage();
                }
            }
        }
        return 0;
    }

    @Override // net.one97.storefront.listeners.IVerticalDataListener
    public void getVerticalCustomData(String str, SFVerticalDataModel sFVerticalDataModel, Map map, IVerticalCallbackListener iVerticalCallbackListener, Context context) {
        str.getClass();
        try {
            Thread.sleep(500L);
            new ArrayList();
        } catch (InterruptedException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42, types: [net.one97.paytm.storefront.SfUPILiteUtils] */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54, types: [net.one97.paytm.storefront.SfUPILiteUtils] */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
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
    @Override // net.one97.storefront.listeners.IVerticalDataListener
    public void getVerticalSFItems(final String str, final SFVerticalDataModel sFVerticalDataModel, Map map, IVerticalCallbackListener iVerticalCallbackListener, final Context context) {
        Object arrayList;
        Object obj;
        final IVerticalCallbackListener iVerticalCallbackListener2 = iVerticalCallbackListener;
        final ?? r10 = "vertical_properties";
        str.getClass();
        JSONArray jSONArray = null;
        IVerticalCallbackListener iVerticalCallbackListener3 = null;
        string = null;
        string = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        switch (str) {
            case "cb_bulk_offers":
                net.one97.paytm.storefront.AAnYcst.eszJ2B0a(sFVerticalDataModel, iVerticalCallbackListener2, context);
                break;
            case "upi_ticker":
                try {
                    fIz14cTt(str, sFVerticalDataModel, map, iVerticalCallbackListener, context);
                    break;
                } catch (Exception unused) {
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "cashback_info":
                try {
                    iVerticalCallbackListener2.onSuccess((ArrayList) new Gson().fromJson(((JSONArray) sFVerticalDataModel.getVerticalData()).toString(), new TypeToken<List<Item>>() { // from class: net.one97.paytm.storefront.SFCommunicationListenerImpl.4
                    }.getType()));
                    break;
                } catch (Exception unused2) {
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "referral_contact":
                if (sFVerticalDataModel != null && sFVerticalDataModel.getOriginalView() != null) {
                    ArrayList arrayList2 = (ArrayList) sFVerticalDataModel.getOriginalView().getStateMap().getOrDefault(SFConstants.ORIGINAL_DESTINATION_ITEMS, new ArrayList());
                    if (arrayList2 == null || arrayList2.size() <= 0 || arrayList2.get(0) == null) {
                        iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    } else {
                        SFJsonObject customProperties = ((Item) ((ArrayList) sFVerticalDataModel.getOriginalView().getStateMap().getOrDefault(SFConstants.ORIGINAL_DESTINATION_ITEMS, new ArrayList())).get(0)).getCustomProperties();
                        customProperties.toString();
                        if (!(customProperties.get("expression") instanceof ArrayList)) {
                            iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                        } else {
                            try {
                                JSONArray jSONArray2 = new JSONArray((Collection) customProperties.get("expression"));
                                jSONArray2.toString();
                                jSONArray = jSONArray2;
                            } catch (Exception unused3) {
                            }
                            if (jSONArray == null) {
                                iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                            } else {
                                ContactsProvider.INSTANCE.fetchContactsWithMultipleQueries(new ContactWithMultipleQueryCallback() { // from class: net.one97.paytm.storefront.O5Z56VT6
                                    @Override // com.paytm.contactsSdk.api.callback.ContactWithMultipleQueryCallback
                                    public final void onContactBatchAvailable(ProfileWithMultipleQueryData profileWithMultipleQueryData) {
                                        this.njNibPNp.hOK23P5(sFVerticalDataModel, iVerticalCallbackListener2, profileWithMultipleQueryData);
                                    }
                                }, jSONArray.toString(), CJRCommonNetworkCall.VerticalId.HOME, false, (List<String>) new ArrayList());
                            }
                        }
                    }
                    break;
                } else {
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    break;
                }
                break;
            case "gmv-streak-widget":
                if (context != null) {
                    try {
                        if (!net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl()) {
                            iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                        } else {
                            new net.one97.paytm.vipcashback.helper.H8UuVVi().eTQUrp(iVerticalCallbackListener2, context, sFVerticalDataModel);
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                        iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                        return;
                    }
                    break;
                } else {
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    break;
                }
                break;
            case "red-carpet":
                if (context != null) {
                    try {
                        if (!net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl()) {
                            iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                        } else {
                            new net.one97.paytm.vipcashback.helper.H8UuVVi().jdF33N(iVerticalCallbackListener2, context, sFVerticalDataModel);
                        }
                    } catch (Exception e11) {
                        e11.getMessage();
                        iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                        return;
                    }
                    break;
                } else {
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    break;
                }
                break;
            case "travel_home":
                try {
                    iVerticalCallbackListener2.onSuccess(fk0tr(sFVerticalDataModel.getOriginalView(), context));
                    break;
                } catch (Exception e12) {
                    e12.toString();
                    return;
                }
                break;
            case "loyalty_info":
                try {
                    if (sFVerticalDataModel.getOriginalView() == null || sFVerticalDataModel.getDestinationItemList() == null || !(sFVerticalDataModel.getDestinationItemList() instanceof List)) {
                        iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    } else {
                        ArrayList arrayList3 = (ArrayList) sFVerticalDataModel.getDestinationItemList();
                        String strOZ7qYn = new AliKj1I().oZ7qYn(sFVerticalDataModel.getOriginalView(), arrayList3);
                        if (strOZ7qYn != null && !strOZ7qYn.isEmpty()) {
                            if (sFVerticalDataModel.getOriginalView().getHeader() == null) {
                                Header header = new Header();
                                header.setImageUrl(strOZ7qYn);
                                sFVerticalDataModel.getOriginalView().setHeader(header);
                            } else {
                                sFVerticalDataModel.getOriginalView().getHeader().setImageUrl(strOZ7qYn);
                            }
                        }
                        SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                        Object verticalData = companion.getVerticalData("PAYTM_FIRST_COINS");
                        Object verticalData2 = companion.getVerticalData("EXPIRYPOINTS");
                        if (verticalData == null || TextUtils.isEmpty((String) verticalData) || verticalData2 == null || TextUtils.isEmpty((String) verticalData2)) {
                            new AliKj1I().zPJpxWz(arrayList3, iVerticalCallbackListener2, context, sFVerticalDataModel.getOriginalView());
                        } else {
                            iVerticalCallbackListener2.onSuccess(Bv3FS.eszJ2B0a.eLbhX59K(arrayList3));
                        }
                    }
                    break;
                } catch (Exception e13) {
                    e13.getMessage();
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "recent-search":
                try {
                    if (sFVerticalDataModel.getOriginalView() != null && sFVerticalDataModel.getOriginalView().getPageMeta() != null && context != null) {
                        try {
                            View originalView = sFVerticalDataModel.getOriginalView();
                            if (originalView != null && originalView.getPropertiesMap() != null && originalView.getPropertiesMap().containsKey("vertical_properties")) {
                                Object obj2 = originalView.getPropertiesMap().get("vertical_properties");
                                if (obj2 instanceof Map) {
                                    Map map2 = (Map) obj2;
                                    if (map2.containsKey("item_bg") && (obj = map2.get("item_bg")) != null) {
                                        string = obj.toString();
                                    }
                                }
                            }
                            ArrayList arrayListIvfTYNl = net.one97.paytm.searchv2.utils.Bv3FS.eszJ2B0a.ivfTYNl(context, string);
                            if (arrayListIvfTYNl == null || arrayListIvfTYNl.isEmpty()) {
                                iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                            } else {
                                arrayListIvfTYNl.size();
                                iVerticalCallbackListener2.onSuccess(arrayListIvfTYNl);
                            }
                        } catch (Exception e14) {
                            iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                            e14.getMessage();
                            return;
                        }
                        break;
                    }
                } catch (Exception unused4) {
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "cb_point":
                try {
                    if (sFVerticalDataModel.getDestinationItemList() instanceof List) {
                        ArrayList[] arrayListArr = {(ArrayList) sFVerticalDataModel.getDestinationItemList()};
                        if (sFVerticalDataModel.getOriginalView() == null || sFVerticalDataModel.getOriginalView().getPageMeta() == null) {
                            HashMap map3 = new HashMap();
                            map3.put("PAYTM_FIRST_COINS", "");
                            map3.put("PAYTM_GOLD_COINS", "");
                            arrayListArr[0] = Bv3FS.eszJ2B0a.aXYSYCVY(arrayListArr[0], map3);
                            sFVerticalDataModel.getOriginalView().getStateMap().put("cb_rendered", Boolean.TRUE);
                            iVerticalCallbackListener2.onSuccess(arrayListArr[0]);
                        } else {
                            HashMap map4 = new HashMap();
                            try {
                                Objects.toString(sFVerticalDataModel.getOriginalView().getPageMeta().get("cashback_points"));
                                if (sFVerticalDataModel.getOriginalView().getPageMeta().get("cashback_points") == JSONObject.NULL || sFVerticalDataModel.getOriginalView().getPageMeta().get("cashback_points") == null) {
                                    d3penA(sFVerticalDataModel, arrayListArr, map4, iVerticalCallbackListener2);
                                } else {
                                    SFJsonObject pageMeta = sFVerticalDataModel.getOriginalView().getPageMeta();
                                    Objects.toString(pageMeta);
                                    try {
                                        try {
                                            iVerticalCallbackListener2 = iVerticalCallbackListener;
                                            Op.RFQ3AA8.njNibPNp.q1ORKN(pageMeta, new N1vNRFSd(sFVerticalDataModel, arrayListArr, map4, iVerticalCallbackListener));
                                            Objects.toString(pageMeta);
                                        } catch (Exception e15) {
                                            e = e15;
                                            iVerticalCallbackListener2 = iVerticalCallbackListener;
                                            iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                                            e.getMessage();
                                        }
                                    } catch (Exception e16) {
                                        e = e16;
                                        iVerticalCallbackListener2 = iVerticalCallbackListener;
                                    }
                                }
                            } catch (Exception e17) {
                                e = e17;
                            }
                        }
                        break;
                    }
                    break;
                } catch (Exception unused5) {
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "cashback_scratch_card":
                new Handler(Looper.getMainLooper()).post(new LNd998w(this, iVerticalCallbackListener2, context));
                break;
            case "cb_active_offers":
                new net.one97.paytm.vipcashback.helper.H8UuVVi().rtsRj(sFVerticalDataModel.getOriginalView(), sFVerticalDataModel.getOriginalView().getmViewTag(), iVerticalCallbackListener2, context);
                break;
            case "ads_magnite":
                try {
                    Objects.toString(map);
                    if (sFVerticalDataModel.getOriginalView() == null || sFVerticalDataModel.getDestinationItemList() == null || !(sFVerticalDataModel.getDestinationItemList() instanceof List)) {
                        iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    } else {
                        ArrayList arrayList4 = (ArrayList) sFVerticalDataModel.getDestinationItemList();
                        ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
                        ItX6BnZf.oZ7qYn(arrayList4, iVerticalCallbackListener2, context, sFVerticalDataModel.getOriginalView());
                    }
                    break;
                } catch (Exception e18) {
                    e18.getMessage();
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "scratch-card-support":
                try {
                    if (context == null) {
                        iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    } else if (!net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl()) {
                        iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    } else {
                        new net.one97.paytm.vipcashback.helper.H8UuVVi().ceTXybVl(iVerticalCallbackListener2, context, sFVerticalDataModel);
                    }
                    break;
                } catch (Exception e19) {
                    e19.getMessage();
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "upi_suggestion":
                try {
                    final int iELbhX59K = net.one97.paytm.home.W7Cnq5.eLbhX59K(sFVerticalDataModel.getOriginalView());
                    net.one97.paytm.homepage.utils.GU39Hcg.eszJ2B0a(new Runnable() { // from class: net.one97.paytm.storefront.AXWzg4r
                        @Override // java.lang.Runnable
                        public final void run() {
                            SFCommunicationListenerImpl.osx7Pl0E(context, iELbhX59K, iVerticalCallbackListener2);
                        }
                    });
                    break;
                } catch (Exception e20) {
                    e20.getMessage();
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "cashback_active_offer":
                new Handler(Looper.getMainLooper()).post(new RFQ3AA8(sFVerticalDataModel, this, iVerticalCallbackListener2, context));
                break;
            case "upi_lite":
                if (p497q7.SFMiYa.PARAM_TYPE_OBJECT.equalsIgnoreCase(sFVerticalDataModel.getDataType())) {
                    SfUPILiteUtils sfUPILiteUtils = new SfUPILiteUtils();
                    try {
                        try {
                            if ((sFVerticalDataModel.getVerticalData() instanceof JSONObject) && (sFVerticalDataModel.getDestinationItemList() instanceof List)) {
                                final ArrayList arrayList5 = (ArrayList) sFVerticalDataModel.getDestinationItemList();
                                final JSONObject jSONObject = (JSONObject) sFVerticalDataModel.getVerticalData();
                                if (arrayList5.size() <= 0 || !sfUPILiteUtils.eLbhX59K(jSONObject)) {
                                    iVerticalCallbackListener3 = iVerticalCallbackListener2;
                                    SfUPILiteUtils sfUPILiteUtils2 = sfUPILiteUtils;
                                    iVerticalCallbackListener3.onSuccess(sfUPILiteUtils2.osx7Pl0E(arrayList5, sfUPILiteUtils2.uTIfLNK0(jSONObject), str));
                                    r10 = sfUPILiteUtils2;
                                } else if (sfUPILiteUtils.rJCQt16(jSONObject)) {
                                    r10 = sfUPILiteUtils;
                                    try {
                                        iVerticalCallbackListener3 = iVerticalCallbackListener2;
                                        UpiPluginUPILiteInteractor.eszJ2B0a.zlPyDfl(jSONObject, new Function1() { // from class: net.one97.paytm.storefront.NUIvmoc
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                return SFCommunicationListenerImpl.aXYSYCVY(iVerticalCallbackListener2, r10, arrayList5, jSONObject, context, str, (String) obj3);
                                            }
                                        });
                                        r10 = r10;
                                    } catch (Exception e21) {
                                        e = e21;
                                        iVerticalCallbackListener3 = iVerticalCallbackListener2;
                                        r10.oyaOvpOs(iVerticalCallbackListener3);
                                        e.getLocalizedMessage();
                                        return;
                                    }
                                } else {
                                    iVerticalCallbackListener3 = iVerticalCallbackListener2;
                                    try {
                                        List listRtsRj = sfUPILiteUtils.rtsRj(arrayList5, jSONObject, null, context, str);
                                        r10 = sfUPILiteUtils;
                                        iVerticalCallbackListener3.onSuccess(listRtsRj);
                                    } catch (Exception e22) {
                                        e = e22;
                                        r10 = sfUPILiteUtils;
                                        r10.oyaOvpOs(iVerticalCallbackListener3);
                                        e.getLocalizedMessage();
                                        return;
                                    }
                                }
                            } else {
                                SfUPILiteUtils sfUPILiteUtils3 = sfUPILiteUtils;
                                iVerticalCallbackListener3 = iVerticalCallbackListener2;
                                sfUPILiteUtils3.sMxPLer(iVerticalCallbackListener3, (ArrayList) sFVerticalDataModel.getDestinationItemList(), str);
                                r10 = sfUPILiteUtils3;
                            }
                        } catch (Exception e23) {
                            e = e23;
                        }
                    } catch (Exception e24) {
                        e = e24;
                        r10 = sfUPILiteUtils;
                    }
                    break;
                } else {
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    break;
                }
                break;
            case "sf-cache-item":
                try {
                    new Pair(new ArrayList(), Boolean.FALSE);
                    View originalView2 = sFVerticalDataModel.getOriginalView();
                    Pair<ArrayList<Item>, Boolean> pairFetchItemsSync = SFArtifact.getInstance().getSfRecentVerticalCacheManager().fetchItemsSync(originalView2.getStorefrontId());
                    Objects.toString(pairFetchItemsSync);
                    if (pairFetchItemsSync.getSecond().booleanValue()) {
                        ArrayList arrayList6 = new ArrayList(pairFetchItemsSync.getFirst());
                        arrayList6.sort(new SFCacheManager().getReccoItemComparatorCreationDate());
                        arrayList = new ArrayList(arrayList6.subList(0, Math.min(SFConstants.MAX_RECENT_CACHE_ITEM.intValue(), arrayList6.size())));
                    } else {
                        arrayList = Collections.EMPTY_LIST;
                    }
                    originalView2.getStateMap().put(SFConstants.CACHE_PROGRESS_ITEMS, arrayList);
                    iVerticalCallbackListener2.onSuccess(arrayList);
                    break;
                } catch (Exception unused6) {
                    return;
                }
                break;
            case "security_shields":
                try {
                    if (!(sFVerticalDataModel.getDestinationItemList() instanceof List)) {
                        iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    } else {
                        iVerticalCallbackListener2.onSuccess(c1pvtY(context, (ArrayList) sFVerticalDataModel.getDestinationItemList()));
                    }
                    break;
                } catch (Exception e25) {
                    e25.toString();
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "mt-upibanks":
                Object verticalData3 = sFVerticalDataModel.getVerticalData();
                if (p497q7.SFMiYa.PARAM_TYPE_OBJECT.equalsIgnoreCase(sFVerticalDataModel.getDataType())) {
                    MoneyTransferSFImplProvider.eszJ2B0a.osx7Pl0E(CJRJarvisApplication.getAppContext(), str, (JsonObject) new Gson().fromJson(verticalData3 != null ? verticalData3.toString() : "", JsonObject.class), iVerticalCallbackListener2);
                    break;
                } else {
                    iVerticalCallbackListener2.onError(new SFVerticalErrorModel());
                    break;
                }
                break;
        }
    }

    @Override // net.one97.storefront.listeners.IVerticalDataListener
    public void getVerticalSFView(String str, SFVerticalDataModel sFVerticalDataModel, Map map, IVerticalCallbackListener iVerticalCallbackListener, Context context) {
        LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
        levelUpUtils.print("getVerticalSFView called for " + str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SITHARA Value for activate_upi_all in cache == ");
        SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
        sb2.append(companion.getVerticalData("activate_upi_all"));
        levelUpUtils.print(sb2.toString());
        levelUpUtils.print("SITHARA Value for qr_widget in cache == " + companion.getVerticalData("qr_widget"));
        levelUpUtils.print("SITHARA Value for mapper_consent in cache == " + companion.getVerticalData("mapper_consent"));
        levelUpUtils.print("SITHARA Value for set_profile_pic in cache == " + companion.getVerticalData("set_profile_pic"));
        str.getClass();
        View view = null;
        switch (str) {
            case "upi_ticker":
                try {
                    List list = (List) sFVerticalDataModel.getDestinationItemList();
                    ArrayList arrayList = (ArrayList) ((View) list.get(0)).mItems;
                    List<View> listZDWsfFRp = SfUPILiteUtils.zDWsfFRp(list);
                    View view2 = null;
                    for (View view3 : listZDWsfFRp) {
                        if (view3.getType().equalsIgnoreCase("smart-icon-scroll-ticker")) {
                            view2 = view3;
                        }
                    }
                    if ((sFVerticalDataModel.getVerticalData() instanceof JSONObject) && (sFVerticalDataModel.getDestinationItemList() instanceof List)) {
                        if (p497q7.SFMiYa.PARAM_TYPE_OBJECT.equalsIgnoreCase(sFVerticalDataModel.getDataType())) {
                            getVerticalSFItems(str, new SFVerticalDataModel(sFVerticalDataModel.getVerticalData(), sFVerticalDataModel.getDataType(), view2 != null ? view2.mItems : null, sFVerticalDataModel.getVerticalProperties(), null), map, new W7Cnq5(view2, listZDWsfFRp, iVerticalCallbackListener), context);
                        } else {
                            if (view2 != null) {
                                view2.mItems = new SfUPILiteUtils().zPJpxWz(arrayList);
                            }
                            wZvYQ(list, view2, iVerticalCallbackListener);
                        }
                    } else if (sFVerticalDataModel.getDestinationItemList() instanceof List) {
                        List list2 = (List) sFVerticalDataModel.getDestinationItemList();
                        view2.mItems = new SfUPILiteUtils().bsO5Vo((ArrayList) ((View) list2.get(0)).mItems, str);
                        wZvYQ(list2, view2, iVerticalCallbackListener);
                    } else {
                        iVerticalCallbackListener.onError(new SFVerticalErrorModel());
                    }
                    break;
                } catch (Exception unused) {
                    iVerticalCallbackListener.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "sf-local-cache":
                jAM6dcNA(context, sFVerticalDataModel, iVerticalCallbackListener);
                break;
            case "status-tracker":
                try {
                    List list3 = (List) sFVerticalDataModel.getDestinationItemList();
                    if (list3 == null || list3.isEmpty()) {
                        iVerticalCallbackListener.onError(new SFVerticalErrorModel());
                    } else {
                        for (View view4 : LevelUpUtils.getFilteredSubViewList((ArrayList) list3)) {
                            if (SFUtils.INSTANCE.validSubView(sFVerticalDataModel.getOriginalView(), view4)) {
                                view = view4;
                                sFVerticalDataModel.getOriginalView().isCacheResponse();
                                list3.size();
                                LevelUpUtils levelUpUtils2 = LevelUpUtils.INSTANCE;
                                View originalView = sFVerticalDataModel.getOriginalView();
                                List<Item> list4 = view.mItems;
                                Objects.requireNonNull(list4);
                                levelUpUtils2.upiLevelUpVerticalDataFormatter(originalView, list4, new GU39Hcg(view, iVerticalCallbackListener));
                                break;
                            }
                        }
                        sFVerticalDataModel.getOriginalView().isCacheResponse();
                        list3.size();
                        LevelUpUtils levelUpUtils3 = LevelUpUtils.INSTANCE;
                        View originalView2 = sFVerticalDataModel.getOriginalView();
                        List<Item> list5 = view.mItems;
                        Objects.requireNonNull(list5);
                        levelUpUtils3.upiLevelUpVerticalDataFormatter(originalView2, list5, new GU39Hcg(view, iVerticalCallbackListener));
                    }
                    break;
                } catch (Exception e10) {
                    e10.getMessage();
                    iVerticalCallbackListener.onError(new SFVerticalErrorModel());
                    return;
                }
                break;
            case "upi_lite":
                if (!p497q7.SFMiYa.PARAM_TYPE_OBJECT.equalsIgnoreCase(sFVerticalDataModel.getDataType())) {
                    iVerticalCallbackListener.onError(new SFVerticalErrorModel());
                    break;
                } else {
                    SfUPILiteUtils sfUPILiteUtils = new SfUPILiteUtils();
                    if ((sFVerticalDataModel.getVerticalData() instanceof JSONObject) && (sFVerticalDataModel.getDestinationItemList() instanceof List)) {
                        List<View> list6 = (List) sFVerticalDataModel.getDestinationItemList();
                        View view5 = null;
                        for (View view6 : list6) {
                            if (view6.getType().equalsIgnoreCase(SFConstants.HEADER_4XN)) {
                                view5 = view6;
                            }
                        }
                        getVerticalSFItems(str, new SFVerticalDataModel(sFVerticalDataModel.getVerticalData(), sFVerticalDataModel.getDataType(), view5 != null ? view5.mItems : null, sFVerticalDataModel.getVerticalProperties(), null), map, new XbU7b(view5, list6, iVerticalCallbackListener), context);
                    } else {
                        sfUPILiteUtils.n84TFkA9(iVerticalCallbackListener);
                    }
                    break;
                }
                break;
        }
    }

    @Override // androidx.lifecycle.VaiTyLF
    public PNhZ1c getViewModelStore() {
        return this.gmzPK;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public List getWishListProductsCache() {
        return (List) new Gson().fromJson(new Gson().toJson(p594te.MY3jR.rtsRj()), new TypeToken<List<WishListProduct>>() { // from class: net.one97.paytm.storefront.SFCommunicationListenerImpl.9
        }.getType());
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
    public final /* synthetic */ void hOK23P5(SFVerticalDataModel sFVerticalDataModel, IVerticalCallbackListener iVerticalCallbackListener, ProfileWithMultipleQueryData profileWithMultipleQueryData) {
        List<Object> listShuffleList;
        Objects.toString(profileWithMultipleQueryData);
        if (profileWithMultipleQueryData.getErrorType() == null) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel());
            return;
        }
        if (profileWithMultipleQueryData.getErrorType() != ContactsErrorType.NO_ERROR || profileWithMultipleQueryData.getContactHashMap() == null) {
            if (profileWithMultipleQueryData.getErrorType() != ContactsErrorType.CONTACT_CONSENT_NOT_ACCEPTED && profileWithMultipleQueryData.getErrorType() != ContactsErrorType.CONTACT_PERMISSION_NOT_GRANTED) {
                iVerticalCallbackListener.onError(new SFVerticalErrorModel());
                return;
            }
            ArrayList arrayList = new ArrayList();
            Item item = new Item();
            item.setTag(SFConstants.REFERRAL_PERMISSION_ERROR_TAG);
            arrayList.add(item);
            iVerticalCallbackListener.onSuccess(arrayList);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, List<ContactModel>> entry : profileWithMultipleQueryData.getContactHashMap().entrySet()) {
            entry.getKey();
            Objects.toString(entry.getValue());
            entry.getValue().size();
            bsO5Vo(arrayList2, entry.getValue(), entry.getKey(), sFVerticalDataModel.getOriginalView());
        }
        arrayList2.toString();
        arrayList2.size();
        try {
            listShuffleList = WidgetUtil.INSTANCE.shuffleList(arrayList2, 0, 7);
        } catch (Exception e10) {
            e10.toString();
            listShuffleList = arrayList2;
        }
        listShuffleList.size();
        if (listShuffleList.size() < 2) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel());
        } else {
            iVerticalCallbackListener.onSuccess(listShuffleList);
        }
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void handleDeepLink(Activity activity, Item item) {
        CJRJarvisApplication.getHomeCommunicator().sMxPLer(false);
        eImdmIyv(activity, item);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void handleDeepLinkopenpop(final Activity activity, final Item item, Item item2, Map map) {
        String str;
        Activity activity2;
        final CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) new Gson().fromJson(new Gson().toJson(item), CJRHomePageItem.class);
        if (cJRHomePageItem != null) {
            str = "paytmmp://" + cJRHomePageItem.getURLType() + p497q7.SFMiYa.DEEPLINK_APPEND_URL + cJRHomePageItem.getURL();
        } else {
            str = "";
        }
        if (map == null) {
            map = new HashMap();
        }
        if (cJRHomePageItem == null || !p594te.MY3jR.oyaOvpOs(cJRHomePageItem.getURLType())) {
            if (!TextUtils.isEmpty(str) && cJRHomePageItem != null) {
                final String uRLType = cJRHomePageItem.getURLType();
                if (TextUtils.isEmpty(cJRHomePageItem.getDeeplink())) {
                    cJRHomePageItem.setDeeplink(cJRHomePageItem.getURL());
                }
                if (!m7KrVcu(cJRHomePageItem.getDeeplink())) {
                    cJRHomePageItem.setDeeplink(n84TFkA9("paytmmp://", uRLType, cJRHomePageItem.getURL()));
                }
                activity2 = activity;
                net.one97.paytm.utils.H8UuVVi.jAM6dcNA(activity2, uRLType, cJRHomePageItem, "", -1, null, false, "", null, new net.one97.paytm.deeplink.Jg4Z0Io9() { // from class: net.one97.paytm.storefront.JmXmcSi
                    @Override // net.one97.paytm.deeplink.Jg4Z0Io9
                    public final void eszJ2B0a(String str2, Bundle bundle, net.one97.paytm.deeplink.JmXmcSi jmXmcSi, CJRCommonNetworkCall.VerticalId verticalId) {
                        this.eszJ2B0a.yiLiUsMh(activity, cJRHomePageItem, item, uRLType, str2, bundle, jmXmcSi, verticalId);
                    }
                });
            }
            supclA(activity2, item2, map);
        }
        map.put("extra_home_data", cJRHomePageItem);
        try {
            p594te.MY3jR.bsO5Vo(activity, cJRHomePageItem.getURLType(), cn2fu(map));
        } catch (Exception e10) {
            e10.getMessage();
        }
        activity2 = activity;
        supclA(activity2, item2, map);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void handleDeeplinkUrl(Context context, Item item) {
        Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(context);
        intentELbhX59K.setAction("android.intent.action.MAIN");
        intentELbhX59K.setData(Uri.EMPTY);
        intentELbhX59K.putExtra("urlToCheck", item.getUrl());
        if (context instanceof Application) {
            intentELbhX59K.addFlags(268468224);
        }
        context.startActivity(intentELbhX59K);
    }

    @Override // net.one97.storefront.listeners.IVerticalDataListener
    public void handleSFViewsViaVertical(Context context, List list) {
        this.i2VlO = new HicDZW(list, new String[]{""}, context);
        net.one97.paytm.dynamicSplash.VVpVRy vVpVRy = net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a;
        if (!vVpVRy.ceTXybVl() || vVpVRy.mK94T() == net.one97.paytm.dynamicSplash.VVpVRy.MY3jR.FINISHED) {
            this.i2VlO.run();
            this.i2VlO = null;
        }
    }

    public final void htsFy(SFVerticalDataModel sFVerticalDataModel, ArrayList[] arrayListArr, HashMap map, IVerticalCallbackListener iVerticalCallbackListener, boolean z10) {
        if (sFVerticalDataModel.getOriginalView().getPageMeta().get("cashback_points") == null && sFVerticalDataModel.getOriginalView().getStateMap().get("cb_rendered") == null) {
            map.put("PAYTM_FIRST_COINS", "");
            map.put("PAYTM_GOLD_COINS", "");
        } else {
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            Object verticalData = companion.getVerticalData("PAYTM_FIRST_COINS");
            Object verticalData2 = companion.getVerticalData("PAYTM_GOLD_COINS");
            map.put("PAYTM_FIRST_COINS", verticalData != null ? (String) verticalData : "");
            map.put("PAYTM_GOLD_COINS", verticalData2 != null ? (String) verticalData2 : "");
        }
        sMxPLer(sFVerticalDataModel, arrayListArr, map, iVerticalCallbackListener, false);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean isDarkThemeEnabled(Context context) {
        return CJRJarvisApplication.isPaytmDarkModeEnabled();
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean isDebug() {
        return false;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean isKibanaResponseNeeded() {
        return false;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean isLoggingEnabled() {
        return isDebug();
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener, net.one97.storefront.listeners.IVerticalDataListener
    public boolean isMethodRegisteredForItemFormatting(String str) {
        return super.isMethodRegisteredForItemFormatting(str);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener, net.one97.storefront.listeners.IVerticalDataListener
    public boolean isMethodRegisteredForViewFormatting(String str) {
        return super.isMethodRegisteredForViewFormatting(str);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean isNotificationUnread() {
        return net.one97.paytm.landingpage.utils.XbU7b.aXYSYCVY() > 0;
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean isProductAlreadyInWishList(Context context, String str) {
        return p594te.MY3jR.n84TFkA9(context, str);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public boolean isSFToggleWidgetSupported() {
        return net.one97.paytm.landingpage.activity.darkmode.MY3jR.eszJ2B0a.zDWsfFRp();
    }

    public final void jAM6dcNA(Context context, SFVerticalDataModel sFVerticalDataModel, IVerticalCallbackListener iVerticalCallbackListener) {
        int iIntValue;
        View view;
        ArrayList arrayList;
        List list = (List) sFVerticalDataModel.getDestinationItemList();
        Object orDefault = sFVerticalDataModel.getOriginalView().getStateMap().getOrDefault("current_subView_index", 0);
        if (orDefault instanceof Integer) {
            iIntValue = ((Integer) orDefault).intValue();
            Objects.toString(orDefault);
        } else {
            Objects.toString(orDefault);
            iIntValue = 0;
        }
        boolean objectToBoolean = SFUtils.INSTANCE.parseObjectToBoolean(sFVerticalDataModel.getOriginalView().getStateMap().get(SFConstants.LEVEL_UP_EVENT_FLUX_FIRED));
        Objects.toString(sFVerticalDataModel.getOriginalView().getStateMap().get(SFConstants.ITEM_TAG_UPDATE));
        if (list == null || list.isEmpty()) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel());
            return;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= list.size()) {
                view = null;
                break;
            }
            view = (View) list.get(i10);
            if (i10 >= iIntValue) {
                if (objectToBoolean && view.getmViewTag() != null && Objects.equals(sFVerticalDataModel.getOriginalView().getStateMap().get(SFConstants.ITEM_TAG_UPDATE), view.getmViewTag())) {
                    view.getType();
                    view.getmViewTag();
                    sFVerticalDataModel.getOriginalView().getStateMap().put(SFConstants.SHOULD_SKIP_VKEYS_FORMATTING, Boolean.TRUE);
                } else if (SFUtils.INSTANCE.validSubView(sFVerticalDataModel.getOriginalView(), view)) {
                    view.getType();
                    view.getmViewTag();
                } else {
                    iIntValue = i10 + 1;
                    view.getType();
                    view.getmViewTag();
                }
                iIntValue = i10;
                break;
            }
            view.getType();
            view.getmViewTag();
            i10++;
        }
        list.size();
        if (view == null) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel());
            return;
        }
        view.toString();
        String str = view.getmViewTag();
        if (str == null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(view);
            iVerticalCallbackListener.onSuccess(arrayList2);
            return;
        }
        boolean zEgsKh = egsKh(str);
        view.getStateMap().put(SFConstants.LEVEL_UP_IS_COMPLETED, Boolean.valueOf(zEgsKh));
        sFVerticalDataModel.getOriginalView().getStateMap().put("current_subView_index", Integer.valueOf(iIntValue));
        if ("security_shield".equalsIgnoreCase(str)) {
            if (zEgsKh) {
                arrayList = new ArrayList();
                List<Item> list2 = view.mItems;
                if (list2 != null && !list2.isEmpty()) {
                    arrayList.add(view.mItems.get(0));
                }
            } else {
                arrayList = c1pvtY(context, (ArrayList) view.mItems);
                if (arrayList.isEmpty() && !view.mItems.isEmpty()) {
                    arrayList.add(view.mItems.get(0));
                    view.getStateMap().put(SFConstants.LEVEL_UP_IS_COMPLETED, Boolean.TRUE);
                }
            }
            view.setItems(arrayList);
            view.mItems.size();
        } else if (SFConstants.PERSONALISED_UPI_ID_VIEW_TAG.equalsIgnoreCase(str)) {
            view.mItems.size();
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(view);
        view.mItems.size();
        arrayList3.size();
        Objects.toString(sFVerticalDataModel.getOriginalView().getStateMap());
        Objects.toString(((View) arrayList3.get(0)).getStateMap());
        iVerticalCallbackListener.onSuccess(arrayList3);
    }

    public final void jNLC3lHE(String str, String str2, String str3, String str4, String str5, String str6, String str7, Bundle bundle, net.one97.paytm.deeplink.JmXmcSi jmXmcSi, CJRCommonNetworkCall.VerticalId verticalId) {
        if (jmXmcSi != null) {
            try {
                if (jmXmcSi.aXYSYCVY()) {
                    return;
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty(p497q7.SFMiYa.DEEP_LINK_URL, str7);
                jsonObject.addProperty(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, str6);
                jsonObject.addProperty("isComingFromNotification", Boolean.valueOf(bundle != null));
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("fn", "SFDeeplinkResult");
                jsonObject2.addProperty("cm", "deeplink_result_failure");
                jsonObject2.addProperty("cm1", str);
                if (verticalId != null) {
                    jsonObject2.addProperty("cm2", verticalId.toString());
                }
                if (!TextUtils.isEmpty(str2)) {
                    jsonObject2.addProperty("sn", str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    jsonObject2.addProperty("cm3", str3);
                }
                if (!TextUtils.isEmpty(str4)) {
                    jsonObject2.addProperty("cm4", str4);
                }
                jsonObject2.addProperty("cv", Integer.valueOf(akPTh9t(str4)));
                jsonObject2.addProperty("cv1", Integer.valueOf(akPTh9t(str5)));
                if (jmXmcSi.eszJ2B0a() != null) {
                    jsonObject2.addProperty("em", jmXmcSi.eszJ2B0a());
                }
                jsonObject2.add("deepLinkLogData", jsonObject);
                logPayloadOnKibana(jsonObject2.toString(), SDKConstants.EventType.ApiLog);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public final JSONObject jdF33N(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject((Map) obj);
            if (jSONObject.has("profile_detail") && jSONObject.get("profile_detail") != null && (jSONObject.get("profile_detail") instanceof JSONObject)) {
                return (JSONObject) jSONObject.get("profile_detail");
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return null;
    }

    public final void kOOHmYh(Context context, String str) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.xAepMXB(PI2oT3rO.RFQ3AA8.ApiLog.stringValue);
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.CHAT.value);
        n1vNRFSd.pIeOLUO0(str);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiError.stringValue, context);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void logErrorResponse(int i10, HashMap map) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.leZeY(wtGiK9b(map, "response_type"));
        n1vNRFSd.k3b39g5(wtGiK9b(map, "product_id"));
        n1vNRFSd.bYzRfh(wtGiK9b(map, "mid"));
        n1vNRFSd.yRR2N(gA0EO(wtGiK9b(map, SFConstants.RESPONSE_SIZE)));
        String strWtGiK9b = wtGiK9b(map, SFConstants.KIBANA_LOG_TYPE);
        if (StringUtils.isEmpty(strWtGiK9b)) {
            net.one97.paytm.storefront.RFQ3AA8.aXYSYCVY(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError);
        } else {
            net.one97.paytm.storefront.RFQ3AA8.eszJ2B0a(n1vNRFSd, strWtGiK9b);
        }
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void logPayloadOnKibana(String str, String str2) {
        try {
            net.one97.paytm.storefront.RFQ3AA8.eszJ2B0a((PI2oT3rO.N1vNRFSd) SFGsonUtils.INSTANCE.getPojo(str, PI2oT3rO.N1vNRFSd.class, true), str2);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final boolean m7KrVcu(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("paytmmp") || str.startsWith("paytmmall");
    }

    public final void myMyVU(JSONObject jSONObject, final boolean[] zArr, final Object[] objArr, final Runnable runnable) {
        SfUPILiteUtils sfUPILiteUtils = new SfUPILiteUtils();
        if (!sfUPILiteUtils.eLbhX59K(jSONObject)) {
            zArr[1] = true;
            objArr[3] = Boolean.TRUE;
            runnable.run();
        } else {
            if (sfUPILiteUtils.rJCQt16(jSONObject)) {
                UpiPluginUPILiteInteractor.eszJ2B0a.zlPyDfl(jSONObject, new Function1() { // from class: net.one97.paytm.storefront.U080F
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SFCommunicationListenerImpl.zDWsfFRp(objArr, zArr, runnable, (String) obj);
                    }
                });
                return;
            }
            zArr[1] = true;
            objArr[2] = Boolean.TRUE;
            runnable.run();
        }
    }

    public final String n84TFkA9(String str, String str2, String str3) {
        String str4;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        if (TextUtils.isEmpty(str3)) {
            str4 = "";
        } else {
            str4 = p497q7.SFMiYa.DEEPLINK_APPEND_URL + str3;
        }
        sb2.append(str4);
        return sb2.toString();
    }

    public final String nyeBEo(String str, ContactModel contactModel) {
        if (str.endsWith("contact=")) {
            return str.concat(contactModel.getSanitisedNumber() != null ? contactModel.getSanitisedNumber() : "");
        }
        return str;
    }

    public final void oFBLnx7(View view) {
        if (view == null || view.getItems() == null || view.getItems().size() <= 0 || view.isCacheResponse()) {
            return;
        }
        HashMap map = new HashMap();
        Context context = SFArtifact.getInstance().getContext();
        map.put(GAUtil.EVENT, "custom_event");
        map.put("screenName", view.getGaKey());
        map.put("event_category", view.getmViewTag());
        map.put("event_action", "app_data_config_loaded");
        map.put("view_id", view.getId());
        map.put("item_id", view.getItems().get(0).getmId());
        map.put("vertical_name", view.getVerticalName());
        if (p497q7.LNd998w.iQPti(context)) {
            map.put("event_label", "logged_in");
        } else {
            map.put("event_label", "logged_out");
        }
        sendCustomEventWithMap("custom_event", map, context);
    }

    @Override // net.one97.storefront.listeners.ICartChangeListener
    public void onCartChanged(Context context, String str) {
        CJRCart cJRCart;
        if (str == null || (cJRCart = (CJRCart) net.one97.paytm.storefront.W7Cnq5.aXYSYCVY(p594te.MY3jR.fk0tr(context, str), CJRCart.class)) == null) {
            return;
        }
        O0DWnU.yxejkub(context, cJRCart.getCount());
        O0DWnU.jAM6dcNA(context, String.valueOf(cJRCart.getOrderTotal()));
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void openLoginScreen(Context context) {
        Intent intent = new Intent();
        intent.putExtra("VERTICAL_NAME", "marketplace");
        zlPyDfl((Activity) context, intent, SFConstants.TargetScreenType.SCREEN_TYPE_LOGIN, 111);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void openTargetScreen(Activity activity, String str, Intent intent) {
        zlPyDfl(activity, intent, str, IntCompanionObject.MAX_VALUE);
    }

    public final void oqgjooY(List list, SFVerticalDataModel sFVerticalDataModel, ArrayList[] arrayListArr, HashMap map, IVerticalCallbackListener iVerticalCallbackListener) {
        list.size();
        Objects.toString(sFVerticalDataModel.getOriginalView().getPageMeta().get("cashback_points"));
        if (list.size() > 0) {
            Iterator it2 = list.iterator();
            boolean z10 = false;
            while (it2.hasNext()) {
                Item item = (Item) it2.next();
                item.getTag();
                item.getmTitle();
                if ("PAYTM_FIRST_COINS".equals(item.getTag())) {
                    String str = item.getmTitle();
                    map.put("PAYTM_FIRST_COINS", str != null ? str : "");
                    map.toString();
                } else if ("PAYTM_GOLD_COINS".equals(item.getTag())) {
                    String str2 = item.getmTitle();
                    map.put("PAYTM_GOLD_COINS", str2 != null ? str2 : "");
                    map.toString();
                }
                z10 = true;
            }
            if (z10) {
                map.hashCode();
                sMxPLer(sFVerticalDataModel, arrayListArr, map, iVerticalCallbackListener, true);
                return;
            }
        }
        map.putAll(eTQUrp(sFVerticalDataModel, sFVerticalDataModel.getOriginalView().getPageMeta()));
        htsFy(sFVerticalDataModel, arrayListArr, map, iVerticalCallbackListener, false);
    }

    public final void oyaOvpOs(CJRHomePageItem cJRHomePageItem) {
        if (cJRHomePageItem == null || TextUtils.isEmpty(cJRHomePageItem.getURL()) || cJRHomePageItem.getURL().startsWith("paytmmp")) {
            return;
        }
        cJRHomePageItem.setUrl(UrlUtils.appendQueryParameter(cJRHomePageItem.getURL(), "isMGV", SDKConstants.FALSE));
    }

    public String pXVfQS(Context context) {
        return C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.TRAVEL_HOME).bsO5Vo("travel_source_data", "", false);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public String postRequestBodyForV2() {
        return net.one97.paytm.utils.PGzD6265.mK94T(CJRJarvisApplication.getAppContext(), null, null);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void removeFromWishList(Context context, SFNetworkService.Callback callback, String str) {
        p594te.MY3jR.jdF33N(context, str, callback);
    }

    public final /* synthetic */ void rrOpSI(Gson gson, Item item, Context context, D7.RFQ3AA8 rfq3aa8) {
        Exception e10;
        CJRHomePageItem cJRHomePageItem;
        try {
            cJRHomePageItem = (CJRHomePageItem) gson.fromJson(gson.toJson(item), CJRHomePageItem.class);
            try {
                HashMap map = new HashMap();
                map.put("sf_request_id", item.getAdRequestId());
                map.put(GAUtil.SERVER_TIME, item.getServerTime());
                try {
                    Uri uri = Uri.parse(item.getUrl());
                    if (uri != null && ("homeInvoke".equalsIgnoreCase(uri.getHost()) || (uri.getQuery() != null && uri.getQuery().contains("quick_mapper_interstitial")))) {
                        map.put("is_home_invoke", Boolean.TRUE);
                    }
                } catch (Exception unused) {
                }
                cJRHomePageItem.setSourceInfo(map);
                cJRHomePageItem.setViewId(item.getParentId());
            } catch (Exception e11) {
                e10 = e11;
                e10.getMessage();
            }
        } catch (Exception e12) {
            e10 = e12;
            cJRHomePageItem = null;
        }
        if (cJRHomePageItem == null) {
            cJRHomePageItem = new CJRHomePageItem();
        }
        ydGaB1bU(context, cJRHomePageItem, item, item.getGaData());
        rfq3aa8.eszJ2B0a(true);
    }

    public final void rtsRj(CJRHomePageItem cJRHomePageItem, Item item) {
        if (item == null || TextUtils.isEmpty(item.getFunnelSource())) {
            return;
        }
        String strAppendQueryParameterViaUri = UrlUtils.appendQueryParameterViaUri(cJRHomePageItem.getURL(), "fs", item.getFunnelSource(), false);
        cJRHomePageItem.setUrl(strAppendQueryParameterViaUri);
        cJRHomePageItem.mseourl = UrlUtils.appendQueryParameterViaUri(cJRHomePageItem.mseourl, "fs", item.getFunnelSource(), false);
        LogUtils.d("CA-220351", "final Url for item with id " + cJRHomePageItem.getItemID() + " is " + strAppendQueryParameterViaUri);
    }

    public final void sMxPLer(SFVerticalDataModel sFVerticalDataModel, ArrayList[] arrayListArr, HashMap map, IVerticalCallbackListener iVerticalCallbackListener, boolean z10) {
        map.hashCode();
        arrayListArr[0] = Bv3FS.eszJ2B0a.aXYSYCVY(arrayListArr[0], map);
        sFVerticalDataModel.getOriginalView().getStateMap().put("cb_rendered", Boolean.TRUE);
        if (z10 && !sFVerticalDataModel.getOriginalView().isCacheResponse()) {
            sFVerticalDataModel.getOriginalView().getPageMeta().put("cashback_points", JSONObject.NULL);
            Objects.toString(sFVerticalDataModel.getOriginalView().getPageMeta());
        }
        iVerticalCallbackListener.onSuccess(arrayListArr[0]);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void sendCustomEventWithMap(String str, HashMap map, Context context) {
        net.one97.paytm.gtm.LNd998w.xtDvlagA(str, map, context, 0, false);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void sendCustomEventWithMapWithPriority(Context context, String str, HashMap map, int i10, boolean z10) {
        net.one97.paytm.gtm.LNd998w.xtDvlagA(str, map, context, i10, z10);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(context, str, str2, str3, str4, str5, str6);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void sendCustomGTMEventsWithExpData(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        net.one97.paytm.gtm.LNd998w.hFmLjv(context, str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void sendErrorAnalyticsLogs(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PI2oT3rO.N1vNRFSd n1vNRFSd = (PI2oT3rO.N1vNRFSd) new Gson().fromJson(str, PI2oT3rO.N1vNRFSd.class);
        if (z10) {
            net.one97.paytm.storefront.RFQ3AA8.aXYSYCVY(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiLog);
        } else {
            net.one97.paytm.storefront.RFQ3AA8.aXYSYCVY(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiError);
        }
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void sendOpenScreenWithDeviceInfo(String str, String str2, Context context) {
        net.one97.paytm.gtm.LNd998w.wsnPLH(str, str2, context);
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void sendPromotionClickForSmartIconClick(Context context, Item item, String str, String str2, String str3, String str4) {
        try {
            Gson mGson = SFGsonUtils.INSTANCE.getMGson();
            net.one97.paytm.gtm.LNd998w.pYrsb((CJRHomePageItem) mGson.fromJson(mGson.toJson(item), CJRHomePageItem.class), "", context, str, str2, str3, str4);
        } catch (JsonSyntaxException | ArrayIndexOutOfBoundsException e10) {
            e10.getMessage();
        }
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void setActiveOrderCache(ArrayList arrayList) {
        ArrayList arrayList2 = ca3iT;
        int size = arrayList2 == null ? 0 : arrayList2.size();
        sVizei(arrayList);
        if (size != 0) {
            qCP0O();
        }
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void setCartId(Context context, String str) {
        O0DWnU.mTWLV(context, str);
    }

    public final void sgXstV(final Context context, final CJRHomePageItem cJRHomePageItem, final Item item) {
        net.one97.paytm.utils.H8UuVVi.oyaOvpOs("", context, cJRHomePageItem.getURLType(), cJRHomePageItem, "", 0, null, false, "", new net.one97.paytm.deeplink.Jg4Z0Io9() { // from class: net.one97.paytm.storefront.XR9Xco
            @Override // net.one97.paytm.deeplink.Jg4Z0Io9
            public final void eszJ2B0a(String str, Bundle bundle, net.one97.paytm.deeplink.JmXmcSi jmXmcSi, CJRCommonNetworkCall.VerticalId verticalId) {
                this.eszJ2B0a.gOqrBax(context, cJRHomePageItem, item, str, bundle, jmXmcSi, verticalId);
            }
        });
    }

    public final void supclA(Context context, Item item, Map map) {
        if (item == null || map == null) {
            return;
        }
        map.put(p497q7.SFMiYa.LIST_POSITION, Integer.valueOf(item.getPosition()));
        map.put(GAUtil.KEY_PREV_WIDGET_NAME, TextUtils.isEmpty(item.getmTitle()) ? item.getmName() : item.getmTitle());
        p594te.MY3jR.z3luKc(context, (HashMap) map);
    }

    public final void wZvYQ(List list, View view, IVerticalCallbackListener iVerticalCallbackListener) {
        if (list == null || list.size() <= 0) {
            iVerticalCallbackListener.onError(new SFVerticalErrorModel());
            return;
        }
        Iterator it2 = list.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            View view2 = (View) it2.next();
            if (view2.getType().equalsIgnoreCase(SFConstants.HEADER_4XN) || view2.getType().equalsIgnoreCase("smart-icon-scroll-ticker")) {
                list.set(i10, view);
            }
            i10++;
        }
        for (Item item : ((View) list.get(0)).getItems()) {
            item.getmName();
            item.getTag();
        }
        iVerticalCallbackListener.onSuccess(list);
    }

    public final String wtGiK9b(HashMap map, String str) {
        return map.containsKey(str) ? (String) map.get(str) : "";
    }

    public final void ydGaB1bU(Context context, CJRHomePageItem cJRHomePageItem, Item item, Map map) {
        String string;
        String str;
        String str2 = "";
        if (item != null) {
            baBvqf(item);
            if (item.getMUrl() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(item.getMUrl());
                if ("profile_card".equalsIgnoreCase(Uri.parse(item.getMUrl()).getHost())) {
                    str = "?storefront_ui_type=" + item.getStorefrontUiType();
                } else {
                    str = "";
                }
                sb2.append(str);
                string = sb2.toString();
            } else {
                string = "";
            }
            cJRHomePageItem.setUrl(string);
            oyaOvpOs(cJRHomePageItem);
            rtsRj(cJRHomePageItem, item);
            cJRHomePageItem.setUrlType(item.getUrlType() != null ? item.getUrlType() : "");
            cJRHomePageItem.setName(item.getmName());
            str2 = "paytmmp://" + item.getUrlType() + p497q7.SFMiYa.DEEPLINK_APPEND_URL + item.getMUrl();
            if (!TextUtils.isEmpty(item.getSearchQuery())) {
                cJRHomePageItem.setSearchTerm(item.getSearchQuery());
            }
        }
        if (map == null) {
            map = new HashMap();
        }
        if (!p594te.MY3jR.oyaOvpOs(cJRHomePageItem.getURLType())) {
            if (TextUtils.isEmpty(str2) || item == null) {
                return;
            }
            sgXstV(context, cJRHomePageItem, item);
            return;
        }
        map.put("extra_home_data", cJRHomePageItem);
        try {
            p594te.MY3jR.bsO5Vo(context, cJRHomePageItem.getURLType(), cn2fu(map));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final /* synthetic */ void yiLiUsMh(Activity activity, CJRHomePageItem cJRHomePageItem, Item item, String str, String str2, Bundle bundle, net.one97.paytm.deeplink.JmXmcSi jmXmcSi, CJRCommonNetworkCall.VerticalId verticalId) {
        String simpleName;
        LogUtils.d("HomeSFDeeplinkResultHandlerTest", "SFCommunicationListener ::: handleDeepLinkopenpop onResult status == " + jmXmcSi);
        if (activity != null) {
            try {
                simpleName = activity.getClass().getSimpleName();
            } catch (Exception e10) {
                e10.getMessage();
                return;
            }
        } else {
            simpleName = null;
        }
        jNLC3lHE("handle_deeplink_openpop", simpleName, cJRHomePageItem.getItemID(), item != null ? item.getParentId() : null, item != null ? item.getStorefrontId() : null, str, str2, bundle, jmXmcSi, verticalId);
    }

    public final void zlPyDfl(Activity activity, Intent intent, String str, int i10) {
        Class<?> cls;
        if (activity == null || intent == null || activity.isFinishing()) {
            return;
        }
        if (SFConstants.TargetScreenType.SCREEN_TYPE_LOGIN.equalsIgnoreCase(str)) {
            cls = AJRAuthActivity.class;
        } else {
            cls = SFConstants.TargetScreenType.SCREEN_TYPE_EMBED.equalsIgnoreCase(str) ? AJREmbedWebView.class : null;
        }
        if (cls != null) {
            intent.setClass(activity, cls);
            if (i10 != Integer.MAX_VALUE) {
                activity.startActivityForResult(intent, i10);
            } else {
                activity.startActivity(intent);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements Runnable {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ List njNibPNp;
        public final /* synthetic */ String[] vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public class AAnYcst extends HashMap {
            final /* synthetic */ Context val$context;
            final /* synthetic */ View val$nonUIWidget;
            final /* synthetic */ String val$userStage;

            public AAnYcst(View view, Context context, String str) {
                this.val$nonUIWidget = view;
                this.val$context = context;
                this.val$userStage = str;
                put("vertical_name", view.getVerticalName());
                put("event_action", GAUtil.EVENT_ACTION_USER_STAGE_SAVED);
                put(GAUtil.CUSTOMER_ID, SFCommunicationListenerImpl.this.getUserId(context));
                put("event_label", str);
                put(GAUtil.EVENT, "custom_event");
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public class MY3jR extends HashMap {
            final /* synthetic */ View val$nonUIWidget;

            public MY3jR(View view) {
                this.val$nonUIWidget = view;
                put(GAUtil.EVENT, "custom_event");
                put("event_category", view.getmViewTag());
                put("event_action", "app_data_config_home_metadata");
                put("view_id", view.getId());
                put("vertical_name", view.getVerticalName());
            }
        }

        public HicDZW(List list, String[] strArr, Context context) {
            this.njNibPNp = list;
            this.vo5p9AUA = strArr;
            this.gmzPK = context;
        }

        public static /* synthetic */ void eLbhX59K(String str, Context context, View view) {
            if (context != null) {
                net.one97.paytm.home.LNd998w lNd998w = net.one97.paytm.home.LNd998w.eszJ2B0a;
                if (lNd998w.rJCQt16(context, view.getStorefrontId(), str)) {
                    return;
                }
                lNd998w.dUI84(context, str, false);
            }
        }

        public final /* synthetic */ void ivfTYNl(View view, Context context, String str) {
            SFCommunicationListenerImpl.this.sendCustomEventWithMap("custom_event", new AAnYcst(view, context, str), context);
        }

        @Override // java.lang.Runnable
        public void run() {
            final String str;
            for (final View view : this.njNibPNp) {
                if (NonUIDataWidgetFactory.APP_DATA_CONFIG_WIDGET.equals(view.getType())) {
                    SFCommunicationListenerImpl.this.oFBLnx7(view);
                }
                if (view.getmViewTag() == null || com.paytm.network.MY3jR.eszJ2B0a(view.getmViewTag())) {
                    view.getId();
                } else {
                    this.vo5p9AUA[0] = view.getmViewTag();
                    String str2 = this.vo5p9AUA[0];
                    String str3 = this.vo5p9AUA[0];
                    str3.getClass();
                    Item item = null;
                    switch (str3) {
                        case "discovery_metadata":
                            if (this.gmzPK == null) {
                                continue;
                                break;
                            } else {
                                view.toString();
                                String seourl = view.getSeourl();
                                if (!StringUtils.isEmpty(seourl)) {
                                    p455oq.AAnYcst.aXYSYCVY.aXYSYCVY(seourl);
                                }
                                List<Item> items = view.getItems();
                                if (!items.isEmpty()) {
                                    for (Item item2 : items) {
                                        if (item2.getmTag() != null && item2.getmTag().equals("discovery_data")) {
                                            item = item2;
                                            if (item == null && "1".equals(item.getCustomProperties().getString("reminder_api_home"))) {
                                                PDDeeplinkHandler pDDeeplinkHandler = PDDeeplinkHandler.eszJ2B0a;
                                                pDDeeplinkHandler.n84TFkA9(this.gmzPK);
                                                pDDeeplinkHandler.bsO5Vo(this.gmzPK);
                                            }
                                            break;
                                        }
                                    }
                                    if (item == null) {
                                    }
                                }
                                break;
                            }
                            break;
                        case "cashback_metadata":
                            try {
                                if (view.getPageMeta() != null) {
                                    try {
                                        Objects.toString(view.getPageMeta().get("cashback_points"));
                                        if (view.getPageMeta().get("cashback_points") == JSONObject.NULL) {
                                            continue;
                                        } else if (view.getPageMeta().get("cashback_points") != null) {
                                            SFJsonObject pageMeta = view.getPageMeta();
                                            Objects.toString(pageMeta);
                                            Op.RFQ3AA8.njNibPNp.q1ORKN(pageMeta, new RFQ3AA8("HEADER_COIN"));
                                            Objects.toString(pageMeta);
                                        }
                                    } catch (Exception e10) {
                                        e10.getMessage();
                                    }
                                } else {
                                    view.toString();
                                }
                                break;
                            } catch (Exception e11) {
                                e11.getMessage();
                                break;
                            }
                            break;
                        case "cb_ads":
                            Handler handler = new Handler(Looper.getMainLooper());
                            final Context context = this.gmzPK;
                            handler.post(new Runnable() { // from class: net.one97.paytm.storefront.LksRT6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.njNibPNp.zDWsfFRp(context);
                                }
                            });
                            continue;
                            break;
                        case "qr_os_widget":
                            try {
                                view.getItems().size();
                                view.isCacheResponse();
                                if (view.isCacheResponse()) {
                                    continue;
                                } else if (view.getItems() != null && view.getItems().size() > 0) {
                                    Item item3 = view.getItems().get(0);
                                    item3.getMUrl();
                                    item3.getmName();
                                    p740yc.RFQ3AA8.eLbhX59K().zPJpxWz(this.gmzPK, item3.getmName(), item3.getMUrl());
                                }
                                break;
                            } catch (Exception e12) {
                                e12.getMessage();
                                break;
                            }
                            break;
                        case "app_shortcut":
                            if (this.gmzPK == null) {
                                continue;
                                break;
                            } else {
                                List<Item> list = view.mItems;
                                if (list != null && !list.isEmpty() && view.mItems.get(0).getmName() != null) {
                                    Item item4 = view.mItems.get(0);
                                    if (!item4.getmName().isEmpty() && !item4.getMUrl().isEmpty()) {
                                        net.one97.paytm.utils.GU39Hcg.aXYSYCVY().eLbhX59K(SFCommunicationListenerImpl.mK94T(item4));
                                    }
                                }
                                break;
                            }
                            break;
                        case "home_metadata":
                            try {
                                if (this.gmzPK == null) {
                                    continue;
                                } else if (view.getPageMeta() != null) {
                                    SFJsonObject jsonObject = view.getPageMeta().getJsonObject("profile_detail");
                                    if (jsonObject != null) {
                                        String string = jsonObject.getString("mobileMapperStatus");
                                        String str4 = this.vo5p9AUA[0];
                                        if (TextUtils.isEmpty(string)) {
                                            SFCommunicationListenerImpl.this.kOOHmYh(this.gmzPK, "Status is not available in app-data-config meta-data");
                                            ChatDeepLinkHandler.oFBLnx7(this.gmzPK, null);
                                        } else {
                                            ChatDeepLinkHandler.oFBLnx7(this.gmzPK, new com.paytm.android.chat.usecase.Bv3FS(string));
                                        }
                                        SFCommunicationListenerImpl.this.sendCustomEventWithMap("custom_event", new MY3jR(view), this.gmzPK);
                                    } else {
                                        SFCommunicationListenerImpl.this.kOOHmYh(this.gmzPK, "meta-data profile_detail is not available in app-data-config");
                                        String str5 = this.vo5p9AUA[0];
                                    }
                                } else {
                                    SFCommunicationListenerImpl.this.kOOHmYh(this.gmzPK, "meta-data is not available in app-data-config");
                                    String str6 = this.vo5p9AUA[0];
                                }
                                break;
                            } catch (Exception e13) {
                                String str7 = this.vo5p9AUA[0];
                                e13.getMessage();
                                break;
                            }
                            break;
                        case "stage":
                            if (view.getUserContext() != null && view.fetchUserContextInfoFromSource() != null && (str = (String) view.fetchUserContextInfoFromSource()) != null) {
                                CPitRVD.eszJ2B0a(this.gmzPK).wtGiK9b(SFConstants.USER_STAGE, str, false);
                                final Context context2 = this.gmzPK;
                                net.one97.paytm.homepage.utils.GU39Hcg.aXYSYCVY(new Runnable() { // from class: net.one97.paytm.storefront.RkdvoZ
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.njNibPNp.ivfTYNl(view, context2, str);
                                    }
                                }, true);
                                com.paytm.paicommon.HicDZW.aB0u11(str);
                                break;
                            }
                            break;
                        case "right_page_view":
                            net.one97.paytm.landingpage.utils.AXWzg4r.oZ7qYn(this.gmzPK, view);
                            continue;
                            break;
                        case "launch_ads":
                            try {
                                Context context3 = this.gmzPK;
                                if (context3 != null) {
                                    net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a.jNLC3lHE(context3, view);
                                } else {
                                    continue;
                                }
                                break;
                            } catch (Exception e14) {
                                e14.toString();
                                long jLongValue = view.getId() == null ? 123L : view.getId().longValue();
                                Item item5 = new Item();
                                item5.setVerticalName("/");
                                item5.setParentType(view.getType());
                                item5.setParentId(String.valueOf(jLongValue), Long.valueOf(jLongValue));
                                item5.setmId("123");
                                net.one97.paytm.dynamicSplash.VVpVRy.eszJ2B0a.jAM6dcNA(this.gmzPK, e14.getClass().getSimpleName(), item5);
                                break;
                            }
                            break;
                        case "deeplink":
                            break;
                        case "cb_segment":
                            List<Item> list2 = view.mItems;
                            if (list2 == null) {
                                continue;
                                break;
                            } else {
                                if (!list2.isEmpty()) {
                                    Item item6 = view.mItems.get(0);
                                    if (!TextUtils.isEmpty(item6.mTag)) {
                                        CommonUtility.eszJ2B0a.qCP0O(item6.mTag);
                                    }
                                }
                                break;
                            }
                            break;
                        case "app_icon":
                            List<Item> list3 = view.mItems;
                            if (list3 == null) {
                                continue;
                                break;
                            } else {
                                if (list3.size() > 0 && view.mItems.get(0).getmTag() != null) {
                                    final String str8 = view.mItems.get(0).getmTag();
                                    final Context context4 = this.gmzPK;
                                    Task.runOnIOThread(new Runnable() { // from class: net.one97.paytm.storefront.IMpOqqn
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            SFCommunicationListenerImpl.HicDZW.eLbhX59K(str8, context4, view);
                                        }
                                    });
                                }
                                break;
                            }
                            break;
                        case "drop_notification":
                            try {
                                view.getItems().size();
                                view.isCacheResponse();
                                if (view.isCacheResponse() || view.getItems() == null || view.getItems().size() <= 0) {
                                    net.one97.paytm.notification.N1vNRFSd.eszJ2B0a.eszJ2B0a();
                                    continue;
                                } else {
                                    CJRJarvisApplication.getHomeCommunicator().qLLw0g();
                                    if (this.gmzPK != null && CJRJarvisApplication.getHomeCommunicator().qLLw0g()) {
                                        net.one97.paytm.notification.N1vNRFSd.eszJ2B0a.dUI84(this.gmzPK, view);
                                    }
                                }
                                break;
                            } catch (Exception e15) {
                                e15.getMessage();
                                break;
                            }
                            break;
                        case "scan_page_meta_v2":
                            view.toString();
                            p455oq.AAnYcst.aXYSYCVY.eszJ2B0a(view);
                            continue;
                            break;
                        case "pts_segment":
                            List<Item> list4 = view.mItems;
                            if (list4 == null) {
                                continue;
                                break;
                            } else {
                                if (!list4.isEmpty()) {
                                    Item item7 = view.mItems.get(0);
                                    if (!TextUtils.isEmpty(item7.mTag)) {
                                        CommonUtility.eszJ2B0a.e13FQ6(item7.mTag);
                                    }
                                }
                                break;
                            }
                            break;
                        case "scan_page_meta":
                        case "dark_config":
                            continue;
                            break;
                        default:
                            view.getId();
                            String str9 = this.vo5p9AUA[0];
                            Item item8 = view.getItems().get(0);
                            if (item8 == null) {
                                continue;
                                break;
                            } else {
                                view.getId();
                                String str10 = this.vo5p9AUA[0];
                                item8.getmName();
                                break;
                            }
                            break;
                    }
                    try {
                        view.getItems().size();
                        view.isCacheResponse();
                        if (!view.isCacheResponse() && view.getItems() != null && view.getItems().size() > 0) {
                            Item item9 = view.getItems().get(0);
                            item9.getUrl();
                            SFCommunicationListenerImpl.this.gbFHS2(view);
                            SFCommunicationListenerImpl.this.eImdmIyv(this.gmzPK, item9);
                        }
                    } catch (Exception e16) {
                        e16.getMessage();
                    }
                }
            }
        }

        public final /* synthetic */ void zDWsfFRp(Context context) {
            try {
                new net.one97.paytm.vipcashback.helper.H8UuVVi().oqgjooY(SFCommunicationListenerImpl.this, context);
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public class RFQ3AA8 implements IVerticalCallbackListener {
            public final /* synthetic */ String eszJ2B0a;

            public RFQ3AA8(String str) {
                this.eszJ2B0a = str;
            }

            @Override // net.one97.storefront.listeners.IVerticalCallbackListener
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(List list) {
            }

            @Override // net.one97.storefront.listeners.IVerticalCallbackListener
            public void onError(SFVerticalErrorModel sFVerticalErrorModel) {
            }
        }
    }

    @Override // net.one97.storefront.listeners.ISFCommunicationListener
    public void setToggleValue(Context context, String str, boolean z10) {
    }
}
