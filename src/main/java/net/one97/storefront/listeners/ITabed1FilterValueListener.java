package net.one97.storefront.listeners;

import android.util.Pair;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H&J\u001a\u0010\u0005\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H&¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/listeners/ITabed1FilterValueListener;", "", "getUpdatedFilterValues", "Landroid/util/Pair;", "", "getUpdatedFilterCategoryTitleAndValues", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ITabed1FilterValueListener {
    Pair<String, String> getUpdatedFilterCategoryTitleAndValues();

    Pair<String, String> getUpdatedFilterValues();
}
