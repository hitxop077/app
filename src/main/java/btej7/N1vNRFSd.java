package btej7;

import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public int aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public int eszJ2B0a;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int q1ORKN;
    public long qLLw0g;
    public int rjljd6i;
    public int zDWsfFRp;
    public int zPJpxWz;

    public final void aXYSYCVY(long j10, int i10) {
        this.qLLw0g += j10;
        this.q1ORKN += i10;
    }

    public synchronized void eLbhX59K() {
    }

    public void eszJ2B0a(long j10) {
        aXYSYCVY(j10, 1);
    }

    public String toString() {
        return YcaGN.mK94T("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.eszJ2B0a), Integer.valueOf(this.aXYSYCVY), Integer.valueOf(this.eLbhX59K), Integer.valueOf(this.zDWsfFRp), Integer.valueOf(this.ivfTYNl), Integer.valueOf(this.osx7Pl0E), Integer.valueOf(this.dUI84), Integer.valueOf(this.oZ7qYn), Integer.valueOf(this.rjljd6i), Integer.valueOf(this.zPJpxWz), Long.valueOf(this.qLLw0g), Integer.valueOf(this.q1ORKN));
    }
}
