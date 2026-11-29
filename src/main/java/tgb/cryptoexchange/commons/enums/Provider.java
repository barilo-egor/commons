package tgb.cryptoexchange.commons.enums;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/**
 * Провайдеры (семейства кабинетов): варианты одного провайдера (методы, лимиты, отдельные аккаунты).
 * <p>
 * merchant-details может присылать КБ кабинета под именем другого кабинета того же провайдера. Например, все кабинеты
 * ExtasyPay присылают КБ как {@link ProviderAccount#EXTASY_PAY}, поэтому ордер по КБ ищется среди всех кабинетов
 * провайдера. Каждый кабинет входит ровно в одного провайдера.
 */
public enum Provider {
    ALFA_TEAM("AlfaTeam", ProviderAccount.ALFA_TEAM, ProviderAccount.ALFA_TEAM_WT, ProviderAccount.ALFA_TEAM_QR),
    ONLY_PAYS("OnlyPays", ProviderAccount.ONLY_PAYS),
    EVO_PAY("EvoPay", ProviderAccount.EVO_PAY),
    HONEY_MONEY("HoneyMoney", ProviderAccount.HONEY_MONEY),
    CROCO_PAY("CrocoPay", ProviderAccount.CROCO_PAY),
    BIT_ZONE("BitZone", ProviderAccount.BIT_ZONE),
    ONYX_PAY("OnyxPay", ProviderAccount.ONYX_PAY),
    EXTASY_PAY(
                    "ExtasyPay",
            ProviderAccount.EXTASY_PAY,
            ProviderAccount.EXTASY_PAY_PDF,
            ProviderAccount.EXTASY_PAY_QR_NSPK,
            ProviderAccount.EXTASY_PAY_QR_VIET
    ),
    PAY_LEE("PayLee", ProviderAccount.PAY_LEE, ProviderAccount.PAY_LEE_QR),
    PAYSCROW(
                    "Payscrow",
            ProviderAccount.PAYSCROW,
            ProviderAccount.PAYSCROW_HIGH_CHECK,
            ProviderAccount.PAYSCROW_WHITE_TRIANGLE,
            ProviderAccount.PAYSCROW_SIM,
            ProviderAccount.PAYSCROW_LOW,
            ProviderAccount.PAYSCROW_TRANSGRAN
    ),
    GEO_TRANSFER("GeoTransfer", ProviderAccount.GEO_TRANSFER),
    ROSTRAST("Rostrast", ProviderAccount.ROSTRAST),
    STORM_TRADE("StormTrade", ProviderAccount.STORM_TRADE, ProviderAccount.STORM_TRADE_13),
    SETTLE_X("SettleX", ProviderAccount.SETTLE_X, ProviderAccount.SETTLE_X_15),
    PLATA("Plata", ProviderAccount.PLATA_PAYMENT, ProviderAccount.PLATA_18),
    YOLO("Yolo", ProviderAccount.YOLO, ProviderAccount.YOLO_SIM),
    NOROS("Noros", ProviderAccount.NOROS, ProviderAccount.NOROS_HIGH_CHECK),
    FIAT_CUT("FiatCut", ProviderAccount.FIAT_CUT),
    CASH_OUT("Cash Out", ProviderAccount.CASH_OUT),
    PW_PAY("PWPay", ProviderAccount.PW_PAY),
    GOAT_X("GOATX", ProviderAccount.GOAT_X, ProviderAccount.GOAT_X_SIM),
    LOTRIEN("Lotrien", ProviderAccount.LOTRIEN, ProviderAccount.LOTRIEN_PDF),
    GAMBIT("Gambit", ProviderAccount.GAMBIT, ProviderAccount.GAMBIT_SIM),
    ASGARD("Asgard", ProviderAccount.ASGARD, ProviderAccount.ASGARD_WT, ProviderAccount.ASGARD_SIM, ProviderAccount.ASGARD_HIGH_CHECK),
    DEORA("Deora", ProviderAccount.DEORA, ProviderAccount.DEORA_SIM, ProviderAccount.DEORA_LOW_CHECK, ProviderAccount.DEORA_PDF),
    MERIDIAN_PAY(
                    "MeridianPay",
            ProviderAccount.MERIDIAN_PAY,
            ProviderAccount.MERIDIAN_PAY_HIGH_CHECK,
            ProviderAccount.MERIDIAN_PAY_LOW_CHECK,
            ProviderAccount.MERIDIAN_PAY_SIM,
            ProviderAccount.MERIDIAN_PAY_NSPK
    ),
    SOUZ("Souz", ProviderAccount.SOUZ, ProviderAccount.SOUZ_SBP_QR, ProviderAccount.SOUZ_SIM, ProviderAccount.SOUZ_PDF),
    BASE_51("Base 51", ProviderAccount.BASE_51, ProviderAccount.BASE_51_SIM, ProviderAccount.BASE_51_LOW_CHECK, ProviderAccount.BASE_51_HIGH_CHECK),
    PRISMA_PAY("Prisma Pay", ProviderAccount.PRISMA_PAY),
    BUCKS_PAY("Bucks Pay", ProviderAccount.BUCKS_PAY, ProviderAccount.BUCKS_PAY_SIM),
    MANY_PAY("Many Pay", ProviderAccount.MANY_PAY, ProviderAccount.MANY_PAY_HIGH_CHECK, ProviderAccount.MANY_PAY_LOW_CHECK),
    PAYSYNC("PaySync", ProviderAccount.PAYSYNC),
    CUBE("Cube", ProviderAccount.CUBE, ProviderAccount.CUBE_LOW_CHECK, ProviderAccount.CUBE_HIGH_CHECK, ProviderAccount.CUBE_SIM),
    RS_PAY("RSPay", ProviderAccount.RS_PAY, ProviderAccount.RS_PAY_BT),
    WAT("Wat", ProviderAccount.WAT, ProviderAccount.WAT_SIM, ProviderAccount.WAT_PDF),
    TRON_EX(
                    "TronEx",
            ProviderAccount.TRON_EX_SIM,
            ProviderAccount.TRON_EX_BT,
            ProviderAccount.TRON_EX_QR,
            ProviderAccount.TRON_EX_PDF,
            ProviderAccount.TRON_EX_DEEP_LINK
    ),
    PRIME_WALLET("PrimeWallet", ProviderAccount.PRIME_WALLET, ProviderAccount.PRIME_WALLET_LOW_CHECK, ProviderAccount.PRIME_WALLET_HIGH_CHECK),
    BAY_PAY("BayPay", ProviderAccount.BAY_PAY, ProviderAccount.BAY_PAY_LOW_CHECK, ProviderAccount.BAY_PAY_HIGH_CHECK),
    HESOYAM("Hesoyam", ProviderAccount.HESOYAM, ProviderAccount.HESOYAM_SIM),
    HELLBIT("HellBit", ProviderAccount.HELLBIT, ProviderAccount.HELLBIT_BT, ProviderAccount.HELLBIT_RECEIPT),
    SMACK_PAY("SmackPay", ProviderAccount.SMACK_PAY),
    BIT_BOLIDE("Bit Bolide", ProviderAccount.BIT_BOLIDE, ProviderAccount.BIT_BOLIDE_DEEP_LINK, ProviderAccount.BIT_BOLIDE_WT),
    VIATRUM("Viatrum", ProviderAccount.VIATRUM),
    CANPAY("CanPay", ProviderAccount.CANPAY);

    private final String displayName;

    private final Set<ProviderAccount> accounts;

    Provider(String displayName, ProviderAccount first, ProviderAccount... rest) {
        this.displayName = displayName;
        this.accounts = Collections.unmodifiableSet(EnumSet.of(first, rest));
    }

    /**
     * @return название провайдера для показа пользователю
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * @return кабинеты провайдера
     */
    public Set<ProviderAccount> getAccounts() {
        return accounts;
    }

    /**
     * Возвращает провайдера, к которому относится кабинет.
     *
     * @param account кабинет провайдера
     * @return провайдер, в который входит кабинет
     * @throws IllegalArgumentException если кабинет не входит ни в одного провайдера
     */
    public static Provider of(ProviderAccount account) {
        return Arrays.stream(values())
                .filter(provider -> provider.accounts.contains(account))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Не задан провайдер для кабинета " + account));
    }
}
