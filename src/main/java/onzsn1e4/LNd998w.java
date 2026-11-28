package onzsn1e4;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.extensions.MulticastConsumer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w implements j55dy3h5.MY3jR {
    public final androidx.window.core.LNd998w aXYSYCVY;
    public final ReentrantLock eLbhX59K;
    public final WindowLayoutComponent eszJ2B0a;
    public final Map ivfTYNl;
    public final Map osx7Pl0E;
    public final Map zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public MY3jR(Object obj) {
            super(1, obj, MulticastConsumer.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((WindowLayoutInfo) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(WindowLayoutInfo p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((MulticastConsumer) this.receiver).accept(p10);
        }
    }

    public LNd998w(WindowLayoutComponent component, androidx.window.core.LNd998w consumerAdapter) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(consumerAdapter, "consumerAdapter");
        this.eszJ2B0a = component;
        this.aXYSYCVY = consumerAdapter;
        this.eLbhX59K = new ReentrantLock();
        this.zDWsfFRp = new LinkedHashMap();
        this.ivfTYNl = new LinkedHashMap();
        this.osx7Pl0E = new LinkedHashMap();
    }

    @Override // j55dy3h5.MY3jR
    public void aXYSYCVY(wodoxfe.MY3jR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.eLbhX59K;
        reentrantLock.lock();
        try {
            Context context = (Context) this.ivfTYNl.get(callback);
            if (context == null) {
                return;
            }
            MulticastConsumer multicastConsumer = (MulticastConsumer) this.zDWsfFRp.get(context);
            if (multicastConsumer == null) {
                return;
            }
            multicastConsumer.eLbhX59K(callback);
            this.ivfTYNl.remove(callback);
            if (multicastConsumer.aXYSYCVY()) {
                this.zDWsfFRp.remove(context);
                androidx.window.core.LNd998w.AAnYcst aAnYcst = (androidx.window.core.LNd998w.AAnYcst) this.osx7Pl0E.remove(multicastConsumer);
                if (aAnYcst != null) {
                    aAnYcst.dispose();
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final WindowLayoutComponent eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // j55dy3h5.MY3jR
    public void eszJ2B0a(Context context, Executor executor, wodoxfe.MY3jR callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, vCeOCsg.HLoxRpHUp);
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.eLbhX59K;
        reentrantLock.lock();
        try {
            MulticastConsumer multicastConsumer = (MulticastConsumer) this.zDWsfFRp.get(context);
            if (multicastConsumer != null) {
                multicastConsumer.eszJ2B0a(callback);
                this.ivfTYNl.put(callback, context);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                MulticastConsumer multicastConsumer2 = new MulticastConsumer(context);
                this.zDWsfFRp.put(context, multicastConsumer2);
                this.ivfTYNl.put(callback, context);
                multicastConsumer2.eszJ2B0a(callback);
                if (!(context instanceof Activity)) {
                    multicastConsumer2.accept(new WindowLayoutInfo(CollectionsKt.emptyList()));
                    return;
                } else {
                    this.osx7Pl0E.put(multicastConsumer2, this.aXYSYCVY.eLbhX59K(this.eszJ2B0a, Reflection.getOrCreateKotlinClass(WindowLayoutInfo.class), "addWindowLayoutInfoListener", "removeWindowLayoutInfoListener", (Activity) context, new MY3jR(multicastConsumer2)));
                }
            }
            Unit unit2 = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
