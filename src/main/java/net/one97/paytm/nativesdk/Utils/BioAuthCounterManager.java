package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002#$B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007J\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0002J,\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0016\u0010\u001a\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0002J&\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u000f\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\rH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/BioAuthCounterManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "registerOptOut", "", "isFeatureSuppressed", "", "nowMillis", "", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "loadTiers", "", "Lnet/one97/paytm/nativesdk/Utils/BioAuthCounterManager$OptOutTier;", "parseTier", "gtmKey", "", "fallback", "loadEvents", "retentionMs", "retainEventsWithin", "timestamps", "saveEvents", "events", "countEventsInLast", "", "windowMs", "loadSuppressedUntil", "()Ljava/lang/Long;", "saveSuppressedUntil", "epochMillis", "OptOutTier", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BioAuthCounterManager {
    private static final OptOutTier DEFAULT_HARD_TIER;
    private static final OptOutTier DEFAULT_MEDIUM_TIER;
    private static final OptOutTier DEFAULT_SOFT_TIER;
    private static final String DELIMITER = ",";
    private static final String KEY_EVENTS = "feature_optOutEvents";
    private static final String KEY_SUPPRESSED_UNTIL = "feature_optOutSuppressedUntil";
    private static final String PREFS_NAME = "BioAuthCounterManager";
    private static final Lazy<BioAuthCounterManager> shared$delegate;
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u000eH\u0007J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\r\u001a\u00020\u000e8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/BioAuthCounterManager$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_EVENTS", "KEY_SUPPRESSED_UNTIL", "DELIMITER", "DEFAULT_SOFT_TIER", "Lnet/one97/paytm/nativesdk/Utils/BioAuthCounterManager$OptOutTier;", "DEFAULT_MEDIUM_TIER", "DEFAULT_HARD_TIER", "shared", "Lnet/one97/paytm/nativesdk/Utils/BioAuthCounterManager;", "getShared$annotations", "getShared", "()Lnet/one97/paytm/nativesdk/Utils/BioAuthCounterManager;", "shared$delegate", "Lkotlin/Lazy;", "getInstance", "createForTesting", "context", "Landroid/content/Context;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final BioAuthCounterManager createForTesting(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new BioAuthCounterManager(context, null);
        }

        @JvmStatic
        public final BioAuthCounterManager getInstance() {
            return getShared();
        }

        public final BioAuthCounterManager getShared() {
            return (BioAuthCounterManager) BioAuthCounterManager.shared$delegate.getValue();
        }

        private Companion() {
        }

        @JvmStatic
        public static /* synthetic */ void getShared$annotations() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/BioAuthCounterManager$OptOutTier;", "", "count", "", "windowMs", "", "suppressionMs", "<init>", "(IJJ)V", "getCount", "()I", "getWindowMs", "()J", "getSuppressionMs", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OptOutTier {
        private final int count;
        private final long suppressionMs;
        private final long windowMs;

        public OptOutTier(int i10, long j10, long j11) {
            this.count = i10;
            this.windowMs = j10;
            this.suppressionMs = j11;
        }

        public static /* synthetic */ OptOutTier copy$default(OptOutTier optOutTier, int i10, long j10, long j11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = optOutTier.count;
            }
            if ((i11 & 2) != 0) {
                j10 = optOutTier.windowMs;
            }
            if ((i11 & 4) != 0) {
                j11 = optOutTier.suppressionMs;
            }
            return optOutTier.copy(i10, j10, j11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getWindowMs() {
            return this.windowMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getSuppressionMs() {
            return this.suppressionMs;
        }

        public final OptOutTier copy(int count, long windowMs, long suppressionMs) {
            return new OptOutTier(count, windowMs, suppressionMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OptOutTier)) {
                return false;
            }
            OptOutTier optOutTier = (OptOutTier) other;
            return this.count == optOutTier.count && this.windowMs == optOutTier.windowMs && this.suppressionMs == optOutTier.suppressionMs;
        }

        public final int getCount() {
            return this.count;
        }

        public final long getSuppressionMs() {
            return this.suppressionMs;
        }

        public final long getWindowMs() {
            return this.windowMs;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.count) * 31) + Long.hashCode(this.windowMs)) * 31) + Long.hashCode(this.suppressionMs);
        }

        public String toString() {
            return "OptOutTier(count=" + this.count + ", windowMs=" + this.windowMs + ", suppressionMs=" + this.suppressionMs + ")";
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.HOURS;
        long millis = timeUnit.toMillis(24L);
        TimeUnit timeUnit2 = TimeUnit.DAYS;
        DEFAULT_SOFT_TIER = new OptOutTier(2, millis, timeUnit2.toMillis(7L));
        DEFAULT_MEDIUM_TIER = new OptOutTier(3, timeUnit.toMillis(168L), timeUnit2.toMillis(30L));
        DEFAULT_HARD_TIER = new OptOutTier(5, timeUnit.toMillis(720L), timeUnit2.toMillis(90L));
        shared$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.Utils.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BioAuthCounterManager.shared_delegate$lambda$10();
            }
        });
    }

    public /* synthetic */ BioAuthCounterManager(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final int countEventsInLast(List<Long> events, long nowMillis, long windowMs) {
        long j10 = nowMillis - windowMs;
        List<Long> list = events;
        int i10 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            if (((Number) it2.next()).longValue() >= j10 && (i10 = i10 + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i10;
    }

    @JvmStatic
    public static final BioAuthCounterManager createForTesting(Context context) {
        return INSTANCE.createForTesting(context);
    }

    @JvmStatic
    public static final BioAuthCounterManager getInstance() {
        return INSTANCE.getInstance();
    }

    public static final BioAuthCounterManager getShared() {
        return INSTANCE.getShared();
    }

    public static /* synthetic */ boolean isFeatureSuppressed$default(BioAuthCounterManager bioAuthCounterManager, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = System.currentTimeMillis();
        }
        return bioAuthCounterManager.isFeatureSuppressed(j10);
    }

    private final List<Long> loadEvents(long nowMillis, long retentionMs) {
        String string = this.prefs.getString(KEY_EVENTS, null);
        if (string == null) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{DELIMITER}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            Long longOrNull = StringsKt.toLongOrNull((String) it2.next());
            if (longOrNull != null) {
                arrayList.add(longOrNull);
            }
        }
        return retainEventsWithin(nowMillis, arrayList, retentionMs);
    }

    private final Long loadSuppressedUntil() {
        long j10 = this.prefs.getLong(KEY_SUPPRESSED_UNTIL, 0L);
        if (j10 > 0) {
            return Long.valueOf(j10);
        }
        return null;
    }

    private final List<OptOutTier> loadTiers() {
        return CollectionsKt.listOf((Object[]) new OptOutTier[]{parseTier(SDKConstants.GTM_PG_OPT_OUT_COUNTER_HARD, DEFAULT_HARD_TIER), parseTier(SDKConstants.GTM_PG_OPT_OUT_COUNTER_MEDIUM, DEFAULT_MEDIUM_TIER), parseTier(SDKConstants.GTM_PG_OPT_OUT_COUNTER_SOFT, DEFAULT_SOFT_TIER)});
    }

    private final OptOutTier parseTier(String gtmKey, OptOutTier fallback) {
        Integer intOrNull;
        String string = GTMLoader.getString(gtmKey);
        if (string != null && !StringsKt.isBlank(string)) {
            List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{DELIMITER}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
            }
            if (arrayList.size() == 3 && (intOrNull = StringsKt.toIntOrNull((String) arrayList.get(0))) != null) {
                int iIntValue = intOrNull.intValue();
                Long longOrNull = StringsKt.toLongOrNull((String) arrayList.get(1));
                if (longOrNull != null) {
                    long jLongValue = longOrNull.longValue();
                    Long longOrNull2 = StringsKt.toLongOrNull((String) arrayList.get(2));
                    if (longOrNull2 != null) {
                        return new OptOutTier(iIntValue, TimeUnit.HOURS.toMillis(jLongValue), TimeUnit.DAYS.toMillis(longOrNull2.longValue()));
                    }
                }
            }
        }
        return fallback;
    }

    private final List<Long> retainEventsWithin(long nowMillis, List<Long> timestamps, long retentionMs) {
        long j10 = nowMillis - retentionMs;
        ArrayList arrayList = new ArrayList();
        for (Object obj : timestamps) {
            if (((Number) obj).longValue() >= j10) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void saveEvents(List<Long> events) {
        if (events.isEmpty()) {
            SharedPreferences.Editor editorEdit = this.prefs.edit();
            editorEdit.remove(KEY_EVENTS);
            editorEdit.commit();
        } else {
            SharedPreferences.Editor editorEdit2 = this.prefs.edit();
            editorEdit2.putString(KEY_EVENTS, CollectionsKt.joinToString$default(events, DELIMITER, null, null, 0, null, null, 62, null));
            editorEdit2.commit();
        }
    }

    private final void saveSuppressedUntil(long epochMillis) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.remove(KEY_EVENTS);
        editorEdit.putLong(KEY_SUPPRESSED_UNTIL, epochMillis);
        editorEdit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BioAuthCounterManager shared_delegate$lambda$10() {
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        return new BioAuthCounterManager(appContext);
    }

    public final boolean isFeatureSuppressed() {
        return isFeatureSuppressed$default(this, 0L, 1, null);
    }

    public final void registerOptOut() {
        Long lValueOf;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<OptOutTier> listLoadTiers = loadTiers();
        Iterator<T> it2 = listLoadTiers.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        long windowMs = ((OptOutTier) it2.next()).getWindowMs();
        while (it2.hasNext()) {
            long windowMs2 = ((OptOutTier) it2.next()).getWindowMs();
            if (windowMs < windowMs2) {
                windowMs = windowMs2;
            }
        }
        List<Long> mutableList = CollectionsKt.toMutableList((Collection) loadEvents(jCurrentTimeMillis, windowMs));
        mutableList.add(Long.valueOf(jCurrentTimeMillis));
        List<Long> listRetainEventsWithin = retainEventsWithin(jCurrentTimeMillis, mutableList, windowMs);
        Iterator<T> it3 = listLoadTiers.iterator();
        do {
            lValueOf = null;
            if (!it3.hasNext()) {
                break;
            }
            OptOutTier optOutTier = (OptOutTier) it3.next();
            long j10 = jCurrentTimeMillis;
            List<Long> list = listRetainEventsWithin;
            int iCountEventsInLast = countEventsInLast(list, j10, optOutTier.getWindowMs());
            listRetainEventsWithin = list;
            jCurrentTimeMillis = j10;
            if (iCountEventsInLast >= optOutTier.getCount()) {
                lValueOf = Long.valueOf(optOutTier.getSuppressionMs() + jCurrentTimeMillis);
            }
        } while (lValueOf == null);
        if (lValueOf == null) {
            saveEvents(listRetainEventsWithin);
        } else {
            Long lLoadSuppressedUntil = loadSuppressedUntil();
            saveSuppressedUntil(lLoadSuppressedUntil != null ? Math.max(lLoadSuppressedUntil.longValue(), lValueOf.longValue()) : lValueOf.longValue());
        }
    }

    public final void reset() {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.remove(KEY_EVENTS);
        editorEdit.remove(KEY_SUPPRESSED_UNTIL);
        editorEdit.commit();
    }

    private BioAuthCounterManager(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
    }

    public final boolean isFeatureSuppressed(long nowMillis) {
        Long lLoadSuppressedUntil = loadSuppressedUntil();
        return lLoadSuppressedUntil != null && lLoadSuppressedUntil.longValue() > nowMillis;
    }
}
