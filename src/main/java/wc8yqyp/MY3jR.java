package wc8yqyp;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import java.nio.ByteBuffer;
import t3jmd7k.GMtmhHQ;
import t3jmd7k.QChIE25g;
import t3jmd7k.ZKBAd;
import zo31g.N1vNRFSd;
import zo31g.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends N1vNRFSd {
    public QChIE25g eLbhX59K;
    public final ZKBAd eszJ2B0a = new ZKBAd();
    public final GMtmhHQ aXYSYCVY = new GMtmhHQ();

    @Override // zo31g.N1vNRFSd
    public Metadata aXYSYCVY(RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer) {
        Metadata.Entry spliceNullCommand;
        QChIE25g qChIE25g = this.eLbhX59K;
        if (qChIE25g == null || rfq3aa8.dNE3s != qChIE25g.ivfTYNl()) {
            QChIE25g qChIE25g2 = new QChIE25g(rfq3aa8.xINpNt2d);
            this.eLbhX59K = qChIE25g2;
            qChIE25g2.eszJ2B0a(rfq3aa8.xINpNt2d - rfq3aa8.dNE3s);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.eszJ2B0a.ydGaB1bU(bArrArray, iLimit);
        this.aXYSYCVY.yxejkub(bArrArray, iLimit);
        this.aXYSYCVY.jAM6dcNA(39);
        long jOZ7qYn = (((long) this.aXYSYCVY.oZ7qYn(1)) << 32) | ((long) this.aXYSYCVY.oZ7qYn(32));
        this.aXYSYCVY.jAM6dcNA(20);
        int iOZ7qYn = this.aXYSYCVY.oZ7qYn(12);
        int iOZ7qYn2 = this.aXYSYCVY.oZ7qYn(8);
        this.eszJ2B0a.sVizei(14);
        if (iOZ7qYn2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iOZ7qYn2 == 255) {
            spliceNullCommand = PrivateCommand.eszJ2B0a(this.eszJ2B0a, iOZ7qYn, jOZ7qYn);
        } else if (iOZ7qYn2 == 4) {
            spliceNullCommand = SpliceScheduleCommand.eszJ2B0a(this.eszJ2B0a);
        } else if (iOZ7qYn2 != 5) {
            spliceNullCommand = iOZ7qYn2 != 6 ? null : TimeSignalCommand.eszJ2B0a(this.eszJ2B0a, jOZ7qYn, this.eLbhX59K);
        } else {
            spliceNullCommand = SpliceInsertCommand.eszJ2B0a(this.eszJ2B0a, jOZ7qYn, this.eLbhX59K);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
