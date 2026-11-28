package net.one97.storefront.utils;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0015H\u0002J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0006J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00152\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020\u0017R+\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R#\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lnet/one97/storefront/utils/RecentsManager;", "", "<init>", "()V", "recentSearches", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getRecentSearches", "()Ljava/util/ArrayList;", "recentSearches$delegate", "Lkotlin/Lazy;", "MAX_RECENT_LIST_SIZE", "", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "getRecentList", "", "addItemInRecents", "", "itemName", "addItemInRecentsBG", "recentItems", "isItemExists", "name", "getFilteredRecents", "Lnet/one97/storefront/modal/sfcommon/Item;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "flushRecentsOnLanguageChange", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentsManager {
    private static final int MAX_RECENT_LIST_SIZE = 12;
    public static final RecentsManager INSTANCE = new RecentsManager();

    /* JADX INFO: renamed from: recentSearches$delegate, reason: from kotlin metadata */
    private static final Lazy recentSearches = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.UjGBKKw
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecentsManager.recentSearches_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private static final Lazy gson = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.QChIE25g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecentsManager.gson_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    private RecentsManager() {
    }

    private final void addItemInRecentsBG(String itemName) {
        String strRecentItems;
        try {
            strRecentItems = recentItems(itemName);
        } catch (JsonIOException e10) {
            LogUtils.printStackTrace(e10);
            strRecentItems = "";
        }
        if (strRecentItems == null || strRecentItems.length() <= 0) {
            return;
        }
        SFPreferenceManager.putString("selected_utility", strRecentItems, true);
    }

    private final Gson getGson() {
        return (Gson) gson.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a A[Catch: JSONException -> 0x0032, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0032, blocks: (B:4:0x0011, B:7:0x0018, B:9:0x0024, B:12:0x0034, B:14:0x003a), top: B:19:0x0011 }] */
    private final List<String> getRecentList() {
        ArrayList arrayList = new ArrayList();
        String string = SFPreferenceManager.getString("selected_utility", "", true);
        if (string != null) {
            try {
                if (string.length() != 0) {
                    JSONArray jSONArray = new JSONArray(string);
                    int length = jSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        arrayList.add(jSONArray.get(i10).toString());
                    }
                }
                if (!arrayList.isEmpty()) {
                    getRecentSearches().clear();
                    getRecentSearches().addAll(arrayList);
                }
            } catch (JSONException e10) {
                LogUtils.printStackTrace(e10);
            }
        } else if (!arrayList.isEmpty()) {
            getRecentSearches().clear();
            getRecentSearches().addAll(arrayList);
        }
        return CollectionsKt.toList(getRecentSearches());
    }

    private final ArrayList<String> getRecentSearches() {
        return (ArrayList) recentSearches.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson gson_delegate$lambda$1() {
        return SFGsonUtils.INSTANCE.getMGson();
    }

    private final int isItemExists(String name) {
        Iterator<T> it2 = getRecentSearches().iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            int i11 = i10 + 1;
            if (StringsKt.equals(name, (String) it2.next(), true)) {
                return i10;
            }
            i10 = i11;
        }
        return -1;
    }

    private final String recentItems(String itemName) {
        int iIsItemExists = isItemExists(itemName);
        if (iIsItemExists != -1) {
            Intrinsics.checkNotNull(getRecentSearches().remove(iIsItemExists));
        } else if (getRecentSearches().size() == 12) {
            getRecentSearches().remove(getRecentSearches().size() - 1);
        }
        getRecentSearches().add(0, itemName);
        if (getRecentSearches().isEmpty()) {
            return null;
        }
        return getGson().toJson(getRecentSearches(), new TypeToken<ArrayList<String>>() { // from class: net.one97.storefront.utils.RecentsManager.recentItems.1
        }.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList recentSearches_delegate$lambda$0() {
        return new ArrayList();
    }

    public final void addItemInRecents(String itemName) {
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        addItemInRecentsBG(itemName);
    }

    public final void flushRecentsOnLanguageChange() {
        SFPreferenceManager.putString("selected_utility", "", true);
        getRecentSearches().clear();
    }

    public final List<Item> getFilteredRecents(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = getRecentList().iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            Iterator<T> it3 = view.mItems.iterator();
            int i10 = 0;
            while (it3.hasNext()) {
                int i11 = i10 + 1;
                it3.next();
                if (next != null ? StringsKt.equals(next, view.mItems.get(i10).getmName(), true) : false) {
                    arrayList.add(view.mItems.get(i10));
                }
                i10 = i11;
            }
        }
        return arrayList;
    }
}
