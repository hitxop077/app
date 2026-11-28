package kotlin.test;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0004\u001a\u00020\u0005H\u0000\"\u001c\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"contributors", "", "Lkotlin/test/AsserterContributor;", "kotlin.jvm.PlatformType", "lookupAsserter", "Lkotlin/test/Asserter;", "kotlin-test"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AsserterLookupKt {
    private static final List<AsserterContributor> contributors;

    static {
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(AsserterContributor.class);
        Intrinsics.checkNotNullExpressionValue(serviceLoaderLoad, "load(AsserterContributor::class.java)");
        contributors = CollectionsKt.toList(serviceLoaderLoad);
    }

    public static final Asserter lookupAsserter() {
        Iterator<AsserterContributor> it2 = contributors.iterator();
        while (it2.hasNext()) {
            Asserter asserterContribute = it2.next().contribute();
            if (asserterContribute != null) {
                return asserterContribute;
            }
        }
        return DefaultAsserter.INSTANCE;
    }
}
