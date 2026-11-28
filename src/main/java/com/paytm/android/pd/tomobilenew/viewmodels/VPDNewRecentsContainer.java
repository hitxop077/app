package com.paytm.android.pd.tomobilenew.viewmodels;

import com.paytm.android.pd.base.viewmodel.VPDBaseLegacyViewModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR+\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecentsContainer;", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "Lx4/MY3jR;", "LH3/MY3jR;", "configStore", "LO3/RFQ3AA8;", "communicator", "<init>", "(LH3/MY3jR;LO3/RFQ3AA8;)V", "fdmP9GD", "LH3/MY3jR;", "Ljava/util/HashSet;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "Lkotlin/collections/HashSet;", "vskcqLTQ", "Lkotlin/Lazy;", "vY04b", "()Ljava/util/HashSet;", "newRecentsTabCustomTypesSet", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPDNewRecentsContainer extends VPDBaseLegacyViewModel<p703x4.MY3jR> {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final H3.MY3jR configStore;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy newRecentsTabCustomTypesSet;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPDNewRecentsContainer(H3.MY3jR configStore, O3.RFQ3AA8 communicator) {
        super(communicator);
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.configStore = configStore;
        this.newRecentsTabCustomTypesSet = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDNewRecentsContainer.i8UtiT(this.njNibPNp);
            }
        });
    }

    public static final HashSet i8UtiT(VPDNewRecentsContainer vPDNewRecentsContainer) {
        List listZlPyDfl = vPDNewRecentsContainer.configStore.zlPyDfl();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZlPyDfl, 10));
        Iterator it2 = listZlPyDfl.iterator();
        while (it2.hasNext()) {
            arrayList.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
        }
        return CollectionsKt.toHashSet(arrayList);
    }

    public final HashSet vY04b() {
        return (HashSet) this.newRecentsTabCustomTypesSet.getValue();
    }
}
