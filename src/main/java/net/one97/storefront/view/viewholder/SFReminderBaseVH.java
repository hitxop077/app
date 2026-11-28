package net.one97.storefront.view.viewholder;

import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.SFFluxManager;
import net.one97.storefront.client.internal.SFReminderFluxActions;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0012J/\u0010\u001d\u001a\u00020\u000b2\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0012R2\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010.\u001a\n -*\u0004\u0018\u00010\u00140\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFReminderBaseVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/client/internal/SFReminderFluxActions;", "Landroidx/databinding/VI3TfJlk;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "", "registerFluxManager", "()V", "unregisterFluxManager", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "removeWidget", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "doBinding", "", "data", "refreshReminder", "(Ljava/lang/String;)V", "updateWidgetNoReminderItemLeft", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "filteredList", "updateItemsAfterRefreshReminder", "(Ljava/util/ArrayList;Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/client/internal/SFFluxManager;", "sfFluxManager", "Lnet/one97/storefront/client/internal/SFFluxManager;", "Lnet/one97/storefront/modal/sfcommon/View;", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setView", "reminderItemList", "Ljava/util/ArrayList;", "getReminderItemList", "()Ljava/util/ArrayList;", "setReminderItemList", "(Ljava/util/ArrayList;)V", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SFReminderBaseVH extends ClickableRVChildViewHolder implements SFReminderFluxActions {
    public static final int $stable = 8;
    private String TAG;
    private final androidx.databinding.VI3TfJlk binding;
    private ArrayList<Item> reminderItemList;
    private SFFluxManager sfFluxManager;
    private View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFReminderBaseVH(androidx.databinding.VI3TfJlk binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.sfFluxManager = new SFFluxManager(this);
        this.reminderItemList = new ArrayList<>();
        this.TAG = SFReminderBaseVH.class.getSimpleName();
        registerFluxManager();
    }

    private final void registerFluxManager() {
        this.sfFluxManager.subscribe();
        Objects.toString(this.sfFluxManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeWidget(View view) {
        updateWidgetNoReminderItemLeft(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterFluxManager() {
        Objects.toString(this.sfFluxManager);
        this.sfFluxManager.stopSubscribe();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
    }

    public final ArrayList<Item> getReminderItemList() {
        return this.reminderItemList;
    }

    public final View getView() {
        return this.view;
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void refreshReminder(String data) {
        View view;
        Objects.toString(this.sfFluxManager);
        if (String.valueOf(hashCode()).equals(data) || (view = this.view) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new SFReminderBaseVH$refreshReminder$1$1(this, view, null), 3, null);
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void removeReminder(String str, Function1<? super Boolean, Unit> function1) {
        SFReminderFluxActions.DefaultImpls.removeReminder(this, str, function1);
    }

    public final void setReminderItemList(ArrayList<Item> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.reminderItemList = arrayList;
    }

    public final void setView(View view) {
        this.view = view;
    }

    public void updateItemsAfterRefreshReminder(ArrayList<Item> filteredList, View view) {
        Intrinsics.checkNotNullParameter(filteredList, "filteredList");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void updateWidgetNoReminderItemLeft(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
