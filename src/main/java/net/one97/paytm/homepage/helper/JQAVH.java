package net.one97.paytm.homepage.helper;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.threading.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH extends AfGFIA {
    public final QLaNltKD aXYSYCVY = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eszJ2B0a()));
    public boolean eszJ2B0a;

    public static final void ivfTYNl(final JQAVH jqavh) throws InterruptedException {
        Thread.sleep(SprintConfig.DEFAULT_CACHE_TIMEOUT);
        if (jqavh.eszJ2B0a) {
            return;
        }
        Task.runOnMainThread(new Runnable() { // from class: net.one97.paytm.homepage.helper.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.osx7Pl0E(this.njNibPNp);
            }
        });
    }

    public static final void osx7Pl0E(JQAVH jqavh) {
        Thread.currentThread().getName();
        jqavh.setValue(-1);
    }

    @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public void postValue(Integer num) {
        if (this.eszJ2B0a) {
            return;
        }
        super.postValue(num);
        Thread.currentThread().getName();
        this.eszJ2B0a = true;
    }

    public final void oZ7qYn() {
        super.setValue(null);
        this.eszJ2B0a = false;
    }

    @Override // androidx.lifecycle.ZKBAd
    public void observe(androidx.lifecycle.RkdvoZ owner, RNKsLmd observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.observe(owner, observer);
        Thread.currentThread().getName();
        Task.runOnComputation(new Runnable() { // from class: net.one97.paytm.homepage.helper.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                JQAVH.ivfTYNl(this.njNibPNp);
            }
        });
    }

    @Override // androidx.lifecycle.ZKBAd
    public void observeForever(RNKsLmd observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.observeForever(observer);
        Thread.currentThread().getName();
    }

    @Override // androidx.lifecycle.ZKBAd
    public void removeObserver(RNKsLmd observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.removeObserver(observer);
        Thread.currentThread().getName();
        Objects.toString(observer);
    }

    @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public void setValue(Integer num) {
        if (this.eszJ2B0a) {
            return;
        }
        super.setValue(num);
        Thread.currentThread().getName();
        this.eszJ2B0a = true;
    }
}
