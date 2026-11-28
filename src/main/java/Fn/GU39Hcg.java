package Fn;

import En.ItemData;
import En.JmXmcSi;
import En.LayoutData;
import En.PageData;
import En.PropertiesData;
import En.SfResponseData;
import En.SfUiState;
import En.User;
import En.UserContext;
import En.VI3TfJlk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg {
    public final RFQ3AA8 aXYSYCVY;
    public final Set dUI84;
    public final LNd998w eLbhX59K;
    public final Gn.U080F eszJ2B0a;
    public final List ivfTYNl;
    public Hn.AAnYcst oZ7qYn;
    public final List osx7Pl0E;
    public Map zDWsfFRp;

    public GU39Hcg(Gn.U080F host, RFQ3AA8 interceptors, LNd998w profile) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(profile, "profile");
        this.eszJ2B0a = host;
        this.aXYSYCVY = interceptors;
        this.eLbhX59K = profile;
        this.zDWsfFRp = MapsKt.emptyMap();
        this.ivfTYNl = new ArrayList();
        this.osx7Pl0E = new ArrayList();
        this.dUI84 = new LinkedHashSet();
        this.oZ7qYn = new Hn.AAnYcst();
    }

    public static /* synthetic */ XbU7b jAM6dcNA(GU39Hcg gU39Hcg, SfResponseData sfResponseData, VI3TfJlk vI3TfJlk, XbU7b xbU7b, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            xbU7b = null;
        }
        return gU39Hcg.rJCQt16(sfResponseData, vI3TfJlk, xbU7b);
    }

    public final U080F aXYSYCVY(JmXmcSi jmXmcSi, SfResponseData sfResponseData, VI3TfJlk vI3TfJlk) {
        String type = jmXmcSi.getType();
        if (type == null) {
            return U080F.RFQ3AA8.eszJ2B0a;
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_SMART_CARD_2XN, true)) {
            return In.GU39Hcg.eszJ2B0a.zDWsfFRp(jmXmcSi) ? new U080F.AAnYcst(jmXmcSi) : U080F.MY3jR.eszJ2B0a;
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_SMART_GRID_2XN, true)) {
            return In.GU39Hcg.eszJ2B0a.aXYSYCVY(jmXmcSi) ? new U080F.AAnYcst(jmXmcSi) : U080F.MY3jR.eszJ2B0a;
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_SMART_CAROUSEL_CARD_2XN, true)) {
            return In.GU39Hcg.eszJ2B0a.eszJ2B0a(jmXmcSi) ? new U080F.AAnYcst(jmXmcSi) : U080F.MY3jR.eszJ2B0a;
        }
        if (StringsKt.equals(type, ViewHolderFactory.LAYOUT_SMART_CARD_4XN, true) && !jmXmcSi.getItems().isEmpty()) {
            In.GU39Hcg.eszJ2B0a.eLbhX59K(jmXmcSi);
            return new U080F.AAnYcst(jmXmcSi);
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_SMART_STATUS_TI, true)) {
            return In.GU39Hcg.eszJ2B0a.osx7Pl0E(jmXmcSi);
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_COMBO_CAROUSEL, true) || StringsKt.equals(type, ViewHolderFactory.TYPE_COMBO_TABLE, true)) {
            return In.MY3jR.eszJ2B0a.zDWsfFRp(jmXmcSi);
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_COMBO_VERTICAL, true)) {
            return In.MY3jR.eszJ2B0a.eLbhX59K(jmXmcSi);
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_COMBO_STATIC, true)) {
            return In.MY3jR.eszJ2B0a.eszJ2B0a(jmXmcSi);
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_COMBO_STATIC_V2, true)) {
            return In.MY3jR.eszJ2B0a.aXYSYCVY(jmXmcSi);
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_URGENT_COMMS, true)) {
            return In.LNd998w.eszJ2B0a.ivfTYNl(jmXmcSi, this.eszJ2B0a, vI3TfJlk);
        }
        Set setOsx7Pl0E = In.VVpVRy.eszJ2B0a.osx7Pl0E();
        if (!(setOsx7Pl0E instanceof Collection) || !setOsx7Pl0E.isEmpty()) {
            Iterator it2 = setOsx7Pl0E.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals((String) it2.next(), type, true)) {
                    return In.LNd998w.eszJ2B0a.eLbhX59K(jmXmcSi, this.eszJ2B0a, vI3TfJlk);
                }
            }
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_NATIVE_VIDEO_INLINE, true)) {
            return In.LNd998w.eszJ2B0a.aXYSYCVY(jmXmcSi, this.zDWsfFRp);
        }
        if (StringsKt.equals(type, ViewHolderFactory.DYNAMIC_BANNER_WIDGET, true) || StringsKt.equals(type, ViewHolderFactory.ADS_DYNAMIC_BANNER_WIDGET, true) || StringsKt.equals(type, "banner-curtain", true)) {
            return In.LNd998w.eszJ2B0a.eszJ2B0a(jmXmcSi, vI3TfJlk.ivfTYNl(), this.zDWsfFRp);
        }
        if (StringsKt.equals(type, ViewHolderFactory.TYPE_TOGGLE_BUTTON, true)) {
            return In.LNd998w.eszJ2B0a.zDWsfFRp(jmXmcSi, this.eszJ2B0a);
        }
        if (!StringsKt.equals(type, ViewHolderFactory.LAYOUT_RECENTS, true)) {
            return U080F.RFQ3AA8.eszJ2B0a;
        }
        List listEszJ2B0a = this.eszJ2B0a.ivfTYNl().eszJ2B0a(jmXmcSi);
        if (listEszJ2B0a.isEmpty()) {
            return U080F.MY3jR.eszJ2B0a;
        }
        jmXmcSi.oyaOvpOs(CollectionsKt.toMutableList((Collection) listEszJ2B0a));
        String displayType = jmXmcSi.getDisplayType();
        if (displayType == null || displayType.length() == 0) {
            jmXmcSi.jAM6dcNA(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID);
        }
        jmXmcSi.eTQUrp(jmXmcSi.getDisplayType());
        uTIfLNK0(jmXmcSi, sfResponseData, vI3TfJlk);
        return new U080F.AAnYcst(jmXmcSi);
    }

    public final void dUI84(JmXmcSi jmXmcSi) {
        JsonElement externalConfig = jmXmcSi.getExternalConfig();
        JsonObject jsonObject = externalConfig instanceof JsonObject ? (JsonObject) externalConfig : null;
        if (jsonObject == null) {
            return;
        }
        Object obj = jsonObject.get(SFConstants.DESTINATION_FIELD);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String strDUI84 = jsonPrimitive != null ? jsonPrimitive.dUI84() : null;
        if (StringsKt.equals(strDUI84, SFAsyncDataSourceManager.DESTINATION_VIEW_ITEMS, true) && jmXmcSi.getItems().isEmpty()) {
            return;
        }
        jmXmcSi.getUiState().oZ7qYn("require_external_items", true);
        if (strDUI84 != null && strDUI84.length() != 0) {
            jmXmcSi.getUiState().oZ7qYn(SFConstants.SHOW_SHIMMER, true);
            this.oZ7qYn.aXYSYCVY().add(new Hn.MY3jR(jmXmcSi.getId(), jmXmcSi.getUiState().ivfTYNl(GAUtil.STOREFRONT_ID), strDUI84));
        }
        if (Intrinsics.areEqual(jmXmcSi.getType(), ViewHolderFactory.JOURNEY_WIDGET) || Intrinsics.areEqual(jmXmcSi.getType(), ViewHolderFactory.TYPE_JOURNEY_WIDGET_V2)) {
            jmXmcSi.oyaOvpOs(new ArrayList());
        }
    }

    public final N1vNRFSd eLbhX59K(SfResponseData sfResponseData) {
        String mrequestid;
        String str;
        String separatorColor;
        Integer num;
        User user;
        UserContext context = sfResponseData.getContext();
        if (context != null) {
            mrequestid = context.getMrequestid();
            str = null;
        } else {
            mrequestid = null;
            str = null;
        }
        String gaKey = sfResponseData.getGaKey();
        String str2 = str;
        String verticalName = sfResponseData.getVerticalName();
        LayoutData layout = sfResponseData.getLayout();
        String pageBgColor = layout != null ? layout.getPageBgColor() : str2;
        UserContext context2 = sfResponseData.getContext();
        String userId = (context2 == null || (user = context2.getUser()) == null) ? str2 : user.getUserId();
        LayoutData layout2 = sfResponseData.getLayout();
        Integer separatorHeight = layout2 != null ? layout2.getSeparatorHeight() : str2;
        LayoutData layout3 = sfResponseData.getLayout();
        if (layout3 != null) {
            num = separatorHeight;
            separatorColor = layout3.getSeparatorColor();
        } else {
            Integer num2 = separatorHeight;
            separatorColor = str2;
            num = num2;
        }
        return new N1vNRFSd(mrequestid, gaKey, verticalName, pageBgColor, userId, num, separatorColor);
    }

    public final void eszJ2B0a(JmXmcSi jmXmcSi) {
        PropertiesData propertiesDataEszJ2B0a = En.U080F.eszJ2B0a(jmXmcSi);
        List filterItems = propertiesDataEszJ2B0a != null ? propertiesDataEszJ2B0a.getFilterItems() : null;
        List list = filterItems;
        if (list == null || list.isEmpty() || jmXmcSi.getItems().isEmpty()) {
            return;
        }
        HashSet hashSet = CollectionsKt.toHashSet(filterItems);
        List items = jmXmcSi.getItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            Long id2 = ((ItemData) obj).getId();
            if (!CollectionsKt.contains(hashSet, id2 != null ? id2.toString() : null)) {
                arrayList.add(obj);
            }
        }
        jmXmcSi.oyaOvpOs(CollectionsKt.toMutableList((Collection) arrayList));
    }

    public final void ivfTYNl(ItemData itemData, JmXmcSi jmXmcSi, SfResponseData sfResponseData) {
        HicDZW.aXYSYCVY(itemData.getUiState(), "parent_type", jmXmcSi.getType());
        HicDZW.aXYSYCVY(itemData.getUiState(), "vertical_name", sfResponseData.getVerticalName());
        HicDZW.aXYSYCVY(itemData.getUiState(), "screen_name", sfResponseData.getGaKey());
        HicDZW.aXYSYCVY(itemData.getUiState(), "funnel_source", sfResponseData.getFunnelSource());
        SfUiState uiState = itemData.getUiState();
        UserContext context = sfResponseData.getContext();
        HicDZW.aXYSYCVY(uiState, "ad_request_id", context != null ? context.getMrequestid() : null);
    }

    public final String mTWLV(SfResponseData sfResponseData, VI3TfJlk vI3TfJlk, XbU7b xbU7b) {
        String strRtsRj;
        if (vI3TfJlk.aXYSYCVY() || (strRtsRj = vI3TfJlk.eLbhX59K()) == null) {
            strRtsRj = rtsRj(sfResponseData);
        }
        if (!vI3TfJlk.aXYSYCVY()) {
            if ((xbU7b != null ? xbU7b.aXYSYCVY() : null) != null && xbU7b.zDWsfFRp().eszJ2B0a() != 1) {
                return xbU7b.aXYSYCVY();
            }
        }
        return strRtsRj;
    }

    public final void oZ7qYn(JmXmcSi jmXmcSi, SfResponseData sfResponseData, VI3TfJlk vI3TfJlk, String str) {
        Integer numOZ7qYn;
        In.W7Cnq5 w7Cnq5 = In.W7Cnq5.eszJ2B0a;
        if ((!w7Cnq5.eszJ2B0a(jmXmcSi.getType()) || !vI3TfJlk.osx7Pl0E() || w7Cnq5.zDWsfFRp(jmXmcSi) || w7Cnq5.eLbhX59K(jmXmcSi)) && (numOZ7qYn = w7Cnq5.oZ7qYn(jmXmcSi)) != null) {
            int iIntValue = numOZ7qYn.intValue();
            if (w7Cnq5.dUI84(jmXmcSi) && !this.dUI84.contains(numOZ7qYn) && w7Cnq5.osx7Pl0E(jmXmcSi, str)) {
                uTIfLNK0(jmXmcSi, sfResponseData, vI3TfJlk);
                jmXmcSi.getUiState().osx7Pl0E("sf_widget_type", iIntValue);
                this.dUI84.add(numOZ7qYn);
                this.ivfTYNl.add(jmXmcSi);
            }
        }
    }

    public final void osx7Pl0E(JmXmcSi jmXmcSi, SfResponseData sfResponseData) {
        HicDZW.aXYSYCVY(jmXmcSi.getUiState(), "vertical_name", sfResponseData.getVerticalName());
        HicDZW.aXYSYCVY(jmXmcSi.getUiState(), Ac.RFQ3AA8.GTM_KEY_GA_KEY, sfResponseData.getGaKey());
        HicDZW.aXYSYCVY(jmXmcSi.getUiState(), "storefront_ui_type", jmXmcSi.getStorefrontUiType());
    }

    public final boolean q1ORKN(JmXmcSi jmXmcSi, String str) {
        if (StringsKt.equals(jmXmcSi.getType(), "floating-nav", true) && StringsKt.equals(SFMiYa.eLbhX59K(jmXmcSi, SFConstants.NAV_BAR_TYPE), "v4", true)) {
            return true;
        }
        PropertiesData propertiesDataEszJ2B0a = En.U080F.eszJ2B0a(jmXmcSi);
        String storefrontUiType = propertiesDataEszJ2B0a != null ? propertiesDataEszJ2B0a.getStorefrontUiType() : null;
        if (storefrontUiType == null || storefrontUiType.length() == 0) {
            return true;
        }
        return StringsKt.equals(str, storefrontUiType, true);
    }

    public final boolean qLLw0g(JmXmcSi jmXmcSi, ItemData itemData, VI3TfJlk vI3TfJlk) {
        return this.eLbhX59K.dUI84().aXYSYCVY(jmXmcSi, itemData, vI3TfJlk.osx7Pl0E());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    public final XbU7b rJCQt16(SfResponseData sfResponseData, VI3TfJlk vI3TfJlk, XbU7b xbU7b) {
        Map mapEmptyMap;
        String storefrontUiType;
        List<JmXmcSi> listOsx7Pl0E;
        SfResponseData input = sfResponseData;
        Intrinsics.checkNotNullParameter(input, "input");
        VI3TfJlk platform = vI3TfJlk;
        Intrinsics.checkNotNullParameter(platform, "platform");
        Hn.AAnYcst aAnYcst = new Hn.AAnYcst();
        this.oZ7qYn = aAnYcst;
        aAnYcst.eLbhX59K("sanitization-" + input.getPageId(), true);
        sfResponseData.q1ORKN(vI3TfJlk);
        if (xbU7b == null || (listOsx7Pl0E = xbU7b.osx7Pl0E()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            ArrayList arrayList = new ArrayList();
            for (JmXmcSi jmXmcSi : listOsx7Pl0E) {
                Long id2 = jmXmcSi.getId();
                Pair pair = id2 != null ? TuplesKt.to(Long.valueOf(id2.longValue()), jmXmcSi) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
        }
        this.zDWsfFRp = mapEmptyMap;
        this.ivfTYNl.clear();
        this.osx7Pl0E.clear();
        this.dUI84.clear();
        if (this.eLbhX59K.zDWsfFRp()) {
            storefrontUiType = mTWLV(sfResponseData, vI3TfJlk, xbU7b);
        } else {
            storefrontUiType = input.getStorefrontUiType();
            if (storefrontUiType == null) {
                storefrontUiType = "";
            }
        }
        String str = storefrontUiType;
        String strRtsRj = this.eLbhX59K.zDWsfFRp() ? rtsRj(sfResponseData) : input.getStorefrontUiType();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = input.getPages().iterator();
        while (true) {
            int i10 = 0;
            if (!it2.hasNext()) {
                this.oZ7qYn.eLbhX59K("sanitization-" + sfResponseData.getPageId(), false);
                Pair pairZDWsfFRp = zDWsfFRp(arrayList2, this.ivfTYNl);
                return this.aXYSYCVY.eLbhX59K(new XbU7b(sfResponseData, arrayList2, CollectionsKt.toList(this.ivfTYNl), CollectionsKt.toList(this.osx7Pl0E), (List) pairZDWsfFRp.component2(), (String) pairZDWsfFRp.component1(), strRtsRj, str, sfResponseData.getPageId(), vI3TfJlk.zDWsfFRp(), vI3TfJlk, eLbhX59K(sfResponseData), this.oZ7qYn.eszJ2B0a()));
            }
            PageData pageData = (PageData) it2.next();
            pageData.getQ7.SFMiYa.EXTRAS java.lang.String();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : pageData.getViews()) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JmXmcSi jmXmcSiYxejkub = yxejkub((JmXmcSi) obj, i10, input, platform, str);
                if (jmXmcSiYxejkub != null) {
                    arrayList3.add(jmXmcSiYxejkub);
                    arrayList2.add(jmXmcSiYxejkub);
                }
                input = sfResponseData;
                platform = vI3TfJlk;
                i10 = i11;
            }
            pageData.ivfTYNl(arrayList3);
            input = sfResponseData;
            platform = vI3TfJlk;
        }
    }

    public final void rjljd6i(JmXmcSi jmXmcSi, SfResponseData sfResponseData, VI3TfJlk vI3TfJlk) {
        uTIfLNK0(jmXmcSi, sfResponseData, vI3TfJlk);
        Integer numOZ7qYn = In.W7Cnq5.eszJ2B0a.oZ7qYn(jmXmcSi);
        if (numOZ7qYn != null) {
            jmXmcSi.getUiState().osx7Pl0E("sf_widget_type", numOZ7qYn.intValue());
        }
        this.ivfTYNl.add(jmXmcSi);
    }

    public final String rtsRj(SfResponseData sfResponseData) {
        String storefrontUiType = sfResponseData.getStorefrontUiType();
        if (StringsKt.equals(storefrontUiType, "v1", true) || StringsKt.equals(storefrontUiType, "v2", true)) {
            Intrinsics.checkNotNull(storefrontUiType);
            return storefrontUiType;
        }
        String strEszJ2B0a = this.eszJ2B0a.aXYSYCVY().eszJ2B0a();
        return strEszJ2B0a == null ? "v1" : strEszJ2B0a;
    }

    public final void uTIfLNK0(JmXmcSi jmXmcSi, SfResponseData sfResponseData, VI3TfJlk vI3TfJlk) {
        if (jmXmcSi.getItems().isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(jmXmcSi.getItems().size());
        int i10 = 0;
        for (Object obj : jmXmcSi.getItems()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ItemData itemData = (ItemData) obj;
            itemData.jAM6dcNA(vI3TfJlk);
            if (Lx1jI.eszJ2B0a.eszJ2B0a(itemData.getCustomProperties(), this.eszJ2B0a.dUI84()) && qLLw0g(jmXmcSi, itemData, vI3TfJlk)) {
                In.XbU7b.eszJ2B0a.eszJ2B0a(itemData, this.eszJ2B0a.dUI84());
                ivfTYNl(itemData, jmXmcSi, sfResponseData);
                ItemData itemDataAXYSYCVY = this.aXYSYCVY.aXYSYCVY(itemData, jmXmcSi.getType(), new AAnYcst(sfResponseData, jmXmcSi, i10, vI3TfJlk));
                if (itemDataAXYSYCVY != null) {
                    arrayList.add(itemDataAXYSYCVY);
                }
            }
            i10 = i11;
        }
        jmXmcSi.oyaOvpOs(arrayList);
    }

    public final void uYRSwDm(JmXmcSi jmXmcSi, VI3TfJlk vI3TfJlk) {
        if (jmXmcSi.getSubViews().isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = this.eszJ2B0a.eLbhX59K().currentTimeMillis();
        List subViews = jmXmcSi.getSubViews();
        ArrayList arrayList = new ArrayList();
        for (Object obj : subViews) {
            JmXmcSi jmXmcSi2 = jmXmcSi;
            if (this.eLbhX59K.dUI84().eszJ2B0a(jmXmcSi2, (JmXmcSi) obj, this.eszJ2B0a.dUI84(), this.eszJ2B0a.osx7Pl0E(), jCurrentTimeMillis, this.eLbhX59K.eLbhX59K())) {
                arrayList.add(obj);
            }
            jmXmcSi = jmXmcSi2;
        }
        jmXmcSi.c1pvtY(CollectionsKt.toMutableList((Collection) arrayList));
    }

    public final JmXmcSi yxejkub(JmXmcSi jmXmcSi, int i10, SfResponseData sfResponseData, VI3TfJlk vI3TfJlk, String str) {
        jmXmcSi.bsO5Vo(vI3TfJlk);
        jmXmcSi.sMxPLer(str);
        osx7Pl0E(jmXmcSi, sfResponseData);
        In.XbU7b.eszJ2B0a.aXYSYCVY(jmXmcSi, this.eszJ2B0a.dUI84());
        dUI84(jmXmcSi);
        if (this.eLbhX59K.ivfTYNl()) {
            eszJ2B0a(jmXmcSi);
        }
        if ((this.eLbhX59K.zDWsfFRp() && !q1ORKN(jmXmcSi, str)) || !Lx1jI.eszJ2B0a.eszJ2B0a(jmXmcSi.getPropertiesMap(), this.eszJ2B0a.dUI84())) {
            return null;
        }
        if (this.eLbhX59K.osx7Pl0E()) {
            In.W7Cnq5 w7Cnq5 = In.W7Cnq5.eszJ2B0a;
            if (w7Cnq5.ivfTYNl(jmXmcSi.getType())) {
                oZ7qYn(jmXmcSi, sfResponseData, vI3TfJlk, str);
                return null;
            }
            if (w7Cnq5.aXYSYCVY(jmXmcSi.getType()) && !jmXmcSi.getItems().isEmpty() && !vI3TfJlk.osx7Pl0E()) {
                uTIfLNK0(jmXmcSi, sfResponseData, vI3TfJlk);
                this.osx7Pl0E.add(jmXmcSi);
                return null;
            }
        } else {
            In.W7Cnq5 w7Cnq6 = In.W7Cnq5.eszJ2B0a;
            if (w7Cnq6.ivfTYNl(jmXmcSi.getType())) {
                rjljd6i(jmXmcSi, sfResponseData, vI3TfJlk);
                return null;
            }
            if (w7Cnq6.aXYSYCVY(jmXmcSi.getType())) {
                uTIfLNK0(jmXmcSi, sfResponseData, vI3TfJlk);
                this.osx7Pl0E.add(jmXmcSi);
                return null;
            }
        }
        uTIfLNK0(jmXmcSi, sfResponseData, vI3TfJlk);
        uYRSwDm(jmXmcSi, vI3TfJlk);
        JmXmcSi jmXmcSiZDWsfFRp = this.aXYSYCVY.zDWsfFRp(jmXmcSi, new AAnYcst(sfResponseData, null, i10, vI3TfJlk));
        if (jmXmcSiZDWsfFRp == null) {
            return null;
        }
        U080F u080fAXYSYCVY = this.eLbhX59K.ivfTYNl() ? aXYSYCVY(jmXmcSiZDWsfFRp, sfResponseData, vI3TfJlk) : U080F.RFQ3AA8.eszJ2B0a;
        if (Intrinsics.areEqual(u080fAXYSYCVY, U080F.MY3jR.eszJ2B0a)) {
            return null;
        }
        if (u080fAXYSYCVY instanceof U080F.AAnYcst) {
            U080F.AAnYcst aAnYcst = (U080F.AAnYcst) u080fAXYSYCVY;
            if (aAnYcst.eszJ2B0a() != jmXmcSiZDWsfFRp) {
                uTIfLNK0(aAnYcst.eszJ2B0a(), sfResponseData, vI3TfJlk);
            }
            return aAnYcst.eszJ2B0a();
        }
        if (!Intrinsics.areEqual(u080fAXYSYCVY, U080F.RFQ3AA8.eszJ2B0a)) {
            throw new NoWhenBranchMatchedException();
        }
        boolean z10 = (jmXmcSiZDWsfFRp.getItems().isEmpty() && jmXmcSiZDWsfFRp.getSubViews().isEmpty() && jmXmcSiZDWsfFRp.getViewItems().isEmpty()) ? false : true;
        boolean zAXYSYCVY = In.HicDZW.eszJ2B0a.aXYSYCVY(jmXmcSiZDWsfFRp);
        boolean zELbhX59K = jmXmcSiZDWsfFRp.getUiState().eLbhX59K("require_external_items");
        if (z10 || zAXYSYCVY || zELbhX59K || vI3TfJlk.dUI84()) {
            return jmXmcSiZDWsfFRp;
        }
        return null;
    }

    public final Pair zDWsfFRp(List list, List list2) {
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        Object obj = null;
        int i10 = 0;
        String str2 = null;
        boolean z10 = false;
        while (true) {
            str = "auto";
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JmXmcSi jmXmcSi = (JmXmcSi) next;
            if (zPJpxWz(jmXmcSi, "highlight")) {
                str2 = "highlight";
            }
            if (jmXmcSi.getUiState().eLbhX59K(SFConstants.IS_AUTO_TOOLTIP_PRESENT) || zPJpxWz(jmXmcSi, "auto")) {
                z10 = true;
            }
            if (zPJpxWz(jmXmcSi, "walkthrough")) {
                arrayList.add(new Bv3FS(i10, jmXmcSi.getId(), "walkthrough"));
            }
            i10 = i11;
        }
        for (Object obj2 : list2) {
            Integer numZDWsfFRp = ((JmXmcSi) obj2).getUiState().zDWsfFRp("sf_widget_type");
            if (numZDWsfFRp != null && numZDWsfFRp.intValue() == 104) {
                obj = obj2;
                break;
            }
        }
        JmXmcSi jmXmcSi2 = (JmXmcSi) obj;
        if (jmXmcSi2 != null) {
            if (zPJpxWz(jmXmcSi2, "walkthrough")) {
                arrayList.add(new Bv3FS(-1, jmXmcSi2.getId(), "walkthrough"));
            } else if (zPJpxWz(jmXmcSi2, "highlight")) {
                str2 = "highlight";
            } else if (jmXmcSi2.getUiState().eLbhX59K(SFConstants.IS_AUTO_TOOLTIP_PRESENT) || zPJpxWz(jmXmcSi2, "auto")) {
                z10 = true;
            }
        }
        if (!arrayList.isEmpty()) {
            str = "walkthrough";
        } else if (Intrinsics.areEqual(str2, "highlight") || !z10) {
            str = str2;
        }
        return TuplesKt.to(str, arrayList);
    }

    public final boolean zPJpxWz(JmXmcSi jmXmcSi, String str) {
        JsonObject tooltipMap = jmXmcSi.getTooltipMap();
        JsonElement jsonElement = tooltipMap != null ? (JsonElement) tooltipMap.get(str) : null;
        JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
        return jsonArray != null && (jsonArray.isEmpty() ^ true);
    }

    public /* synthetic */ GU39Hcg(Gn.U080F u080f, RFQ3AA8 rfq3aa8, LNd998w lNd998w, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Gn.U080F.rjljd6i.eszJ2B0a() : u080f, (i10 & 2) != 0 ? RFQ3AA8.eLbhX59K.eszJ2B0a() : rfq3aa8, (i10 & 4) != 0 ? LNd998w.osx7Pl0E.eszJ2B0a() : lNd998w);
    }
}
