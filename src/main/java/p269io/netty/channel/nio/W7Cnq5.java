package p269io.netty.channel.nio;

import java.io.IOException;
import java.nio.channels.Selector;
import java.nio.channels.spi.SelectorProvider;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 extends Selector implements AutoCloseable {
    public final XbU7b njNibPNp;
    public final Selector vo5p9AUA;

    public W7Cnq5(Selector selector, XbU7b xbU7b) {
        this.vo5p9AUA = selector;
        this.njNibPNp = xbU7b;
    }

    @Override // java.nio.channels.Selector, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.vo5p9AUA.close();
    }

    @Override // java.nio.channels.Selector
    public boolean isOpen() {
        return this.vo5p9AUA.isOpen();
    }

    @Override // java.nio.channels.Selector
    public Set keys() {
        return this.vo5p9AUA.keys();
    }

    @Override // java.nio.channels.Selector
    public SelectorProvider provider() {
        return this.vo5p9AUA.provider();
    }

    @Override // java.nio.channels.Selector
    public int select(long j10) {
        this.njNibPNp.zDWsfFRp();
        return this.vo5p9AUA.select(j10);
    }

    @Override // java.nio.channels.Selector
    public int selectNow() {
        this.njNibPNp.zDWsfFRp();
        return this.vo5p9AUA.selectNow();
    }

    @Override // java.nio.channels.Selector
    public Set selectedKeys() {
        return this.vo5p9AUA.selectedKeys();
    }

    @Override // java.nio.channels.Selector
    public Selector wakeup() {
        return this.vo5p9AUA.wakeup();
    }

    @Override // java.nio.channels.Selector
    public int select() {
        this.njNibPNp.zDWsfFRp();
        return this.vo5p9AUA.select();
    }
}
