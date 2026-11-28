package net.one97.storefront.client.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J$\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\tH\u0016¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/client/internal/SFReminderFluxActions;", "Lnet/one97/storefront/client/internal/BaseFluxAction;", "refreshReminder", "", "data", "", "removeReminder", "uniqueId", "callback", "Lkotlin/Function1;", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SFReminderFluxActions extends BaseFluxAction {
    void refreshReminder(String data);

    void removeReminder(String uniqueId, Function1<? super Boolean, Unit> callback);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void removeReminder(SFReminderFluxActions sFReminderFluxActions, String uniqueId, Function1<? super Boolean, Unit> callback) {
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        public static void refreshReminder(SFReminderFluxActions sFReminderFluxActions, String str) {
        }
    }
}
