package p269io.netty.channel.nio;

import Ia.EY5bX;
import Ia.ZKBAd;
import android.support.v4.media.MY3jR;
import java.nio.channels.spi.SelectorProvider;
import java.util.concurrent.Executor;
import p269io.netty.channel.O0DWnU;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.channel.ZTkvew3;
import p269io.netty.channel.ZnYtB8l;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LNd998w extends ZTkvew3 {
    public LNd998w() {
        this(0);
    }

    @Override // Ia.LksRT6
    /* JADX INFO: renamed from: zlPyDfl, reason: merged with bridge method [inline-methods] */
    public QLaNltKD q1ORKN(Executor executor, Object... objArr) {
        SelectorProvider selectorProvider = (SelectorProvider) objArr[0];
        ZnYtB8l znYtB8l = (ZnYtB8l) objArr[1];
        ZKBAd zKBAd = (ZKBAd) objArr[2];
        int length = objArr.length;
        if (length > 3) {
            MY3jR.eszJ2B0a(objArr[3]);
        }
        if (length > 4) {
            MY3jR.eszJ2B0a(objArr[4]);
        }
        return new RFQ3AA8(this, executor, selectorProvider, znYtB8l.eszJ2B0a(), zKBAd, null, null);
    }

    public LNd998w(int i10) {
        this(i10, null);
    }

    public LNd998w(int i10, Executor executor) {
        this(i10, executor, SelectorProvider.provider());
    }

    public LNd998w(int i10, Executor executor, SelectorProvider selectorProvider) {
        this(i10, executor, selectorProvider, O0DWnU.eszJ2B0a);
    }

    public LNd998w(int i10, Executor executor, SelectorProvider selectorProvider, ZnYtB8l znYtB8l) {
        super(i10, executor, selectorProvider, znYtB8l, EY5bX.eszJ2B0a());
    }
}
