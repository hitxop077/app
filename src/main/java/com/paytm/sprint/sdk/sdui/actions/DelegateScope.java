package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.sdui.engine.DataProviderConfigKt;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;", "", "<init>", "(Ljava/lang/String;I)V", "Global", "Local", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum DelegateScope {
    Global,
    Local;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<p739yb.AAnYcst> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.paytm.sprint.sdk.sdui.actions.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DelegateScope._init_$_anonymous_();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope$Companion;", "", "<init>", "()V", "Lyb/AAnYcst;", "Lcom/paytm/sprint/sdk/sdui/actions/DelegateScope;", "serializer", "()Lyb/AAnYcst;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ p739yb.AAnYcst get$cachedSerializer() {
            return (p739yb.AAnYcst) DelegateScope.$cachedSerializer$delegate.getValue();
        }

        public final p739yb.AAnYcst serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ p739yb.AAnYcst _init_$_anonymous_() {
        return Cb.IMpOqqn.eszJ2B0a("com.paytm.sprint.sdk.sdui.actions.DelegateScope", values(), new String[]{DataProviderConfigKt.DATASOURCE_TYPE_GLOBAL, DataProviderConfigKt.DATASOURCE_TYPE_LOCAL}, new Annotation[][]{null, null}, null);
    }

    public static EnumEntries<DelegateScope> getEntries() {
        return $ENTRIES;
    }
}
