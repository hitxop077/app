package androidx.work.impl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QLaNltKD extends lf2n1xp.AAnYcst {
    public QLaNltKD() {
        super(18, 19);
    }

    @Override // lf2n1xp.AAnYcst
    public void migrate(pg42gf77.RFQ3AA8 rfq3aa8) {
        rfq3aa8.qTUhfZ("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
