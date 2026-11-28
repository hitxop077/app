package p492q2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final lf2n1xp.AAnYcst[] aXYSYCVY;
    public static final int eLbhX59K;
    public static final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends lf2n1xp.AAnYcst {
        public AAnYcst(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_USERS ADD COLUMN countryCode TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN channelPinnedAt BIGINT DEFAULT NULL");
            db2.qTUhfZ("CREATE TABLE IF NOT EXISTS `TBL_CHANNELS_temp` (\n`uniqueIdentifier` TEXT NOT NULL UNIQUE, \n`channelUrl` TEXT NOT NULL, \n`syncState` TEXT NOT NULL, \n`version` INTEGER NOT NULL, \n`membership` TEXT, \n`dhash` TEXT, \n`uuid` TEXT, \n`isFake` INTEGER NOT NULL, \n`name` TEXT, \n`coverUrl` TEXT, \n`createdAt` INTEGER, \n`isPinned` INTEGER NOT NULL, \n`draftMessage` TEXT, \n`rawChannel` BLOB, \n`memberCount` INTEGER NOT NULL, \n`myLastRead` INTEGER NOT NULL, \n`unreadMessageCount` INTEGER NOT NULL, \n`unreadMentionCount` INTEGER NOT NULL, \n`data` TEXT, \n`createdBy` TEXT, \n`isBroadcast` INTEGER NOT NULL, \n`customType` TEXT, \n`invitedAt` INTEGER NOT NULL, \n`inviter` TEXT, \n`isDiscoverable` INTEGER NOT NULL, \n`isDistinct` INTEGER NOT NULL, \n`isHidden` INTEGER NOT NULL, \n`isPublic` INTEGER NOT NULL, \n`isPushEnabled` INTEGER NOT NULL, \n`joinedMemberCount` INTEGER NOT NULL, \n`payAllowed` INTEGER NOT NULL, \n`requestAllowed` INTEGER NOT NULL, \n`replyStatus` INTEGER NOT NULL, \n`isValidChannel` INTEGER NOT NULL, \n`lastFileMessagesUpdatedAt` INTEGER, \n`messagePreview_msgId` INTEGER, \n`messagePreview_customType` TEXT, \n`messagePreview_senderId` TEXT, \n`messagePreview_status` TEXT, \n`messagePreview_previewText` TEXT, \n`messagePreview_previewDrawable` TEXT, \n`messagePreview_msgPreviewTimeStamp` INTEGER, \n`messagePreview_upiMsgStatus` TEXT, \n`messagePreview_amount` TEXT, \n`messagePreview_txnStatus` INTEGER, \n`channelMeta_chatType` TEXT, \n`channelMeta_version` INTEGER, \n`channelMeta_membership` TEXT, \n`channelMeta_channelName` TEXT, \n`channelMeta_minSupportVersion` TEXT, \n`channelMeta_channelDefaultName` TEXT, \n`channelMeta_behaviourType` TEXT, \n`channelMeta_namingBehaviour` TEXT, \n`channelMeta_hasSiteIdFilter` INTEGER, \n`channelMeta_filterKey` TEXT, \n`channelMeta_filterValue` TEXT, \n`channelMeta_channelAllowedToShow` INTEGER, \n`channelMeta_channelPayStatus` TEXT,\n`channelPinnedAt` INTEGER,\nPRIMARY KEY(`channelUrl`))");
            db2.qTUhfZ("INSERT OR REPLACE into `TBL_CHANNELS_temp`(\n`uniqueIdentifier`, \n`channelUrl`, \n`syncState`, \n`version`, \n`membership`, \n`dhash`, \n`uuid`, \n`isFake`, \n`name`, \n`coverUrl`, \n`createdAt`, \n`isPinned`, \n`draftMessage`, \n`rawChannel`, \n`memberCount`, \n`myLastRead`, \n`unreadMessageCount`, \n`unreadMentionCount`, \n`data`, \n`createdBy`, \n`isBroadcast`, \n`customType`, \n`invitedAt`, \n`inviter`, \n`isDiscoverable`, \n`isDistinct`, \n`isHidden`, \n`isPublic`, \n`isPushEnabled`, \n`joinedMemberCount`, \n`payAllowed`, \n`requestAllowed`, \n`replyStatus`, \n`isValidChannel`, \n`lastFileMessagesUpdatedAt`, \n`messagePreview_msgId`, \n`messagePreview_customType`, \n`messagePreview_senderId`, \n`messagePreview_status`, \n`messagePreview_previewText`, \n`messagePreview_previewDrawable`, \n`messagePreview_msgPreviewTimeStamp`, \n`messagePreview_upiMsgStatus`, \n`messagePreview_amount`, \n`messagePreview_txnStatus`, \n`channelMeta_chatType`, \n`channelMeta_version`, \n`channelMeta_membership`, \n`channelMeta_channelName`, \n`channelMeta_minSupportVersion`, \n`channelMeta_channelDefaultName`, \n`channelMeta_behaviourType`, \n`channelMeta_namingBehaviour`, \n`channelMeta_hasSiteIdFilter`, \n`channelMeta_filterKey`, \n`channelMeta_filterValue`, \n`channelMeta_channelAllowedToShow`, \n`channelMeta_channelPayStatus`,\n`channelPinnedAt`\n)\n\nSELECT `uniqueIdentifier`, \n`channelUrl`, \n`syncState`, \n`version`, \n`membership`, \n`dhash`, \n`uuid`, \n`isFake`, \n`name`, \n`coverUrl`, \n`createdAt`, \n`isPinned`, \n`draftMessage`, \n`rawChannel`, \n`memberCount`, \n`myLastRead`, \n`unreadMessageCount`, \n`unreadMentionCount`, \n`data`, \n`createdBy`, \n`isBroadcast`, \n`customType`, \n`invitedAt`, \n`inviter`, \n`isDiscoverable`, \n`isDistinct`, \n`isHidden`, \n`isPublic`, \n`isPushEnabled`, \n`joinedMemberCount`, \n`payAllowed`, \n`requestAllowed`, \n`replyStatus`, \n`isValidChannel`, \n`lastFileMessagesUpdatedAt`, \n`messagePreview_msgId`, \n`messagePreview_customType`, \n`messagePreview_senderId`, \n`messagePreview_status`, \n`messagePreview_previewText`, \n`messagePreview_previewDrawable`, \n`messagePreview_msgPreviewTimeStamp`, \n`messagePreview_upiMsgStatus`, \n`messagePreview_amount`, \n`messagePreview_txnStatus`, \n`channelMeta_chatType`, \n`channelMeta_version`, \n`channelMeta_membership`, \n`channelMeta_channelName`, \n`channelMeta_minSupportVersion`, \n`channelMeta_channelDefaultName`, \n`channelMeta_behaviourType`, \n`channelMeta_namingBehaviour`, \n`channelMeta_hasSiteIdFilter`, \n`channelMeta_filterKey`, \n`channelMeta_filterValue`, \n`channelMeta_channelAllowedToShow`, \n`channelMeta_channelPayStatus`,\n`channelPinnedAt` FROM `TBL_CHANNELS`");
            db2.qTUhfZ("DROP TABLE `TBL_CHANNELS`");
            db2.qTUhfZ("ALTER TABLE `TBL_CHANNELS_temp` RENAME TO `TBL_CHANNELS`");
            db2.qTUhfZ("CREATE UNIQUE INDEX IF NOT EXISTS `index_TBL_CHANNELS_uniqueIdentifier` ON `TBL_CHANNELS` (`uniqueIdentifier`)");
            db2.qTUhfZ("CREATE INDEX IF NOT EXISTS `index_TBL_CHANNELS_channelUrl` ON `TBL_CHANNELS` (`channelUrl`)");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends lf2n1xp.AAnYcst {
        public AXWzg4r(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("                CREATE TABLE IF NOT EXISTS `TBL_MESSAGE_HISTORY` (`channelUrl` TEXT PRIMARY KEY NOT NULL, `latestMessageId` INTEGER, `latestMessageTs` INTEGER, `oldestMessageId` INTEGER, `oldestMessageTs` INTEGER)");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends lf2n1xp.AAnYcst {
        public Bv3FS(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN fishnetTs INTEGER DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends lf2n1xp.AAnYcst {
        public GU39Hcg(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN accRefIDType INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_USERS ADD COLUMN accRefIDType INTEGER DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends lf2n1xp.AAnYcst {
        public Gyx10a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_USERS \n    ADD COLUMN bank_subtitle TEXT DEFAULT NULL;");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends lf2n1xp.AAnYcst {
        public HicDZW(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN markAsReadUpdateState TEXT DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends lf2n1xp.AAnYcst {
        public JQAVH(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN channelMeta_inviteSmartLink TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN channelMeta_inviteSmartLinkCreatedAt INTEGER DEFAULT NULL");
            db2.qTUhfZ("CREATE TABLE IF NOT EXISTS `TBL_MEMBERSHIP_STATE`\n(\n`channelUrl` TEXT NOT NULL, \n`sendBirdId` TEXT NOT NULL,\n`memberState` TEXT NOT NULL, \nPRIMARY KEY(`channelUrl`, `sendBirdId`)\n)");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends lf2n1xp.AAnYcst {
        public Jg4Z0Io9(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE ChatMessageEntity ADD COLUMN mention_message_template TEXT DEFAULT NULL");
            db2.qTUhfZ("                    CREATE TABLE IF NOT EXISTS `ChatMentionUserEntity` (`sbId` TEXT PRIMARY KEY NOT NULL, `sbName` TEXT NOT NULL)");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends lf2n1xp.AAnYcst {
        public JmXmcSi(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN messagePreview_amount TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN messagePreview_txnStatus INTEGER DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends lf2n1xp.AAnYcst {
        public LNd998w(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN channelMeta_userPhoneHash TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_USERS ADD COLUMN shouldPersistUnMaskedPhoneNo INTEGER DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends lf2n1xp.AAnYcst {
        public Lx1jI(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastFileMessagesUpdatedAt INTEGER DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends lf2n1xp.AAnYcst {
        public MY3jR(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_USERS ADD COLUMN user_bank_model_primaryBankName TEXT DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends lf2n1xp.AAnYcst {
        public N1vNRFSd(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_msgId INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_customType TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_senderId TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_status TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_previewText TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_msgPreviewTimeStamp INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_messagePayStatus TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN messagePreview_messagePayStatus TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_amount TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_txnStatus INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_previewDrawable TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_upiMsgStatus TEXT DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends lf2n1xp.AAnYcst {
        public NUIvmoc(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("                ALTER TABLE ChatMessageEntity\n                    ADD COLUMN dHash TEXT DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends lf2n1xp.AAnYcst {
        public O5Z56VT6(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN channelMeta_channelPayStatus TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_USERS ADD COLUMN pay_status TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_USERS ADD COLUMN master_pay_status TEXT DEFAULT NULL");
        }
    }

    /* JADX INFO: renamed from: q2.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2200RFQ3AA8 extends lf2n1xp.AAnYcst {
        public C2200RFQ3AA8(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_USERS ADD COLUMN getPaymentInfoSync TEXT DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends lf2n1xp.AAnYcst {
        public SFMiYa(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN messagePreview_msgIdStr TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_msgIdStr TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN isVirtualChannel INTEGER DEFAULT NULL");
            db2.qTUhfZ("UPDATE TBL_CHANNELS\nSET\nmessagePreview_msgIdStr = CASE\n    WHEN messagePreview_msgId IS NOT NULL THEN CAST(messagePreview_msgId AS TEXT)\n    ELSE NULL\nEND,\nlastPinnedMessage_msgIdStr = CASE\n    WHEN lastPinnedMessage_msgId IS NOT NULL THEN CAST(lastPinnedMessage_msgId AS TEXT)\n    ELSE NULL\nEND");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends lf2n1xp.AAnYcst {
        public U080F(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE ChatMessageEntity \n    ADD COLUMN isFromNotificationReply INTEGER DEFAULT NULL;");
            db2.qTUhfZ("ALTER TABLE SendbirdNotification\n    ADD COLUMN timestamp BIGINT DEFAULT NULL;");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends lf2n1xp.AAnYcst {
        public VI3TfJlk(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_USERS\n    ADD COLUMN contact_updated_at BIGINT DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends lf2n1xp.AAnYcst {
        public VVpVRy(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE ChatMessageEntity ADD COLUMN isHidden INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN messageChangeLogToken TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN messagePreview_isMessageHidden INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN messagePreview_updatedAt INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_isMessageHidden INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN lastPinnedMessage_updatedAt INTEGER DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends lf2n1xp.AAnYcst {
        public W7Cnq5(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE ChatMessageEntity ADD COLUMN paymentStatus INTEGER DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends lf2n1xp.AAnYcst {
        public XbU7b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN messageReadAt INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE TBL_CHANNELS ADD COLUMN messageDeliveredAt INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE ChatMessageEntity ADD COLUMN fileSize INTEGER DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE ChatMessageEntity ADD COLUMN thumbnail TEXT DEFAULT NULL");
            db2.qTUhfZ("ALTER TABLE ChatMessageEntity ADD COLUMN fileType TEXT DEFAULT NULL");
        }
    }

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        eszJ2B0a = rfq3aa8;
        aXYSYCVY = new lf2n1xp.AAnYcst[]{rfq3aa8.aXYSYCVY(), rfq3aa8.eLbhX59K(), rfq3aa8.zDWsfFRp(), rfq3aa8.ivfTYNl(), rfq3aa8.osx7Pl0E(), rfq3aa8.dUI84(), rfq3aa8.oZ7qYn(), rfq3aa8.rjljd6i(), rfq3aa8.zPJpxWz(), rfq3aa8.qLLw0g(), rfq3aa8.q1ORKN(), rfq3aa8.uTIfLNK0(), rfq3aa8.uYRSwDm(), rfq3aa8.yxejkub(), rfq3aa8.mTWLV(), rfq3aa8.rJCQt16(), rfq3aa8.jAM6dcNA(), rfq3aa8.rtsRj(), rfq3aa8.oyaOvpOs(), rfq3aa8.n84TFkA9(), rfq3aa8.bsO5Vo(), rfq3aa8.sMxPLer()};
        eLbhX59K = 8;
    }

    public final lf2n1xp.AAnYcst aXYSYCVY() {
        return new Lx1jI(11, 12);
    }

    public final lf2n1xp.AAnYcst bsO5Vo() {
        return new VVpVRy(31, 32);
    }

    public final lf2n1xp.AAnYcst dUI84() {
        return new O5Z56VT6(16, 17);
    }

    public final lf2n1xp.AAnYcst eLbhX59K() {
        return new U080F(12, 13);
    }

    public final lf2n1xp.AAnYcst[] eszJ2B0a() {
        return aXYSYCVY;
    }

    public final lf2n1xp.AAnYcst ivfTYNl() {
        return new Gyx10a(14, 15);
    }

    public final lf2n1xp.AAnYcst jAM6dcNA() {
        return new GU39Hcg(27, 28);
    }

    public final lf2n1xp.AAnYcst mTWLV() {
        return new XbU7b(25, 26);
    }

    public final lf2n1xp.AAnYcst n84TFkA9() {
        return new Bv3FS(30, 31);
    }

    public final lf2n1xp.AAnYcst oZ7qYn() {
        return new AXWzg4r(17, 18);
    }

    public final lf2n1xp.AAnYcst osx7Pl0E() {
        return new NUIvmoc(15, 16);
    }

    public final lf2n1xp.AAnYcst oyaOvpOs() {
        return new JQAVH(29, 30);
    }

    public final lf2n1xp.AAnYcst q1ORKN() {
        return new AAnYcst(21, 22);
    }

    public final lf2n1xp.AAnYcst qLLw0g() {
        return new MY3jR(20, 21);
    }

    public final lf2n1xp.AAnYcst rJCQt16() {
        return new W7Cnq5(26, 27);
    }

    public final lf2n1xp.AAnYcst rjljd6i() {
        return new JmXmcSi(18, 19);
    }

    public final lf2n1xp.AAnYcst rtsRj() {
        return new HicDZW(28, 29);
    }

    public final lf2n1xp.AAnYcst sMxPLer() {
        return new SFMiYa(32, 33);
    }

    public final lf2n1xp.AAnYcst uTIfLNK0() {
        return new C2200RFQ3AA8(22, 23);
    }

    public final lf2n1xp.AAnYcst uYRSwDm() {
        return new LNd998w(23, 24);
    }

    public final lf2n1xp.AAnYcst yxejkub() {
        return new N1vNRFSd(24, 25);
    }

    public final lf2n1xp.AAnYcst zDWsfFRp() {
        return new VI3TfJlk(13, 14);
    }

    public final lf2n1xp.AAnYcst zPJpxWz() {
        return new Jg4Z0Io9(19, 20);
    }
}
