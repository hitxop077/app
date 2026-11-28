package net.one97.storefront.client.internal;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LevelUpUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002¨\u0006\u0005"}, d2 = {"matchesWidgetAlias", "", "Lnet/one97/storefront/modal/sfcommon/View;", "viewTag", "", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SFContainerImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean matchesWidgetAlias(View view, String str) {
        String string;
        if (str == null || str.length() == 0 || (string = view.getPropertiesMap().getString("s_view_tag")) == null || string.length() == 0) {
            return false;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            String lowerCase = StringsKt.trim((CharSequence) it2.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        HashSet hashSet = CollectionsKt.toHashSet(arrayList2);
        LevelUpUtils.INSTANCE.print("widgetAlias = " + string + ", aliasSet = " + hashSet + ", viewtag = " + str);
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return hashSet.contains(lowerCase2);
    }
}
