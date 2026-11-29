package tgb.cryptoexchange.commons.enums;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProviderTest {

    @Test
    @DisplayName("В провайдерах должно быть столько же кабинетов, сколько в перечислении ProviderAccount.")
    void providers_shouldContainAsManyAccountsAsProviderAccountEnum() {
        int accountsInProviders = Arrays.stream(Provider.values())
                .mapToInt(provider -> provider.getAccounts().size())
                .sum();

        assertEquals(ProviderAccount.values().length, accountsInProviders);
    }

    @Test
    @DisplayName("Каждый кабинет должен входить в провайдера.")
    void providers_shouldCoverAllAccounts() {
        Set<ProviderAccount> accountsInProviders = Arrays.stream(Provider.values())
                .flatMap(provider -> provider.getAccounts().stream())
                .collect(Collectors.toCollection(() -> EnumSet.noneOf(ProviderAccount.class)));

        assertEquals(EnumSet.allOf(ProviderAccount.class), accountsInProviders);
    }

    @ParameterizedTest
    @EnumSource(Provider.class)
    @DisplayName("У каждого провайдера должно быть название.")
    void getDisplayName_shouldNotBeBlank(Provider provider) {
        assertFalse(provider.getDisplayName().isBlank());
    }

    @ParameterizedTest
    @CsvSource({
            "TRON_EX,TronEx",
            "PLATA,Plata",
            "BASE_51,Base 51",
            "CASH_OUT,Cash Out"
    })
    @DisplayName("Метод должен вернуть название провайдера.")
    void getDisplayName_shouldReturnName(Provider provider, String expected) {
        assertEquals(expected, provider.getDisplayName());
    }

    @ParameterizedTest
    @EnumSource(ProviderAccount.class)
    @DisplayName("Метод должен вернуть провайдера, в который входит кабинет.")
    void of_shouldReturnProviderContainingAccount(ProviderAccount account) {
        assertTrue(Provider.of(account).getAccounts().contains(account));
    }

    @ParameterizedTest
    @CsvSource({
            "EXTASY_PAY,EXTASY_PAY",
            "EXTASY_PAY_QR_VIET,EXTASY_PAY",
            "TRON_EX_QR,TRON_EX",
            "TRON_EX_DEEP_LINK,TRON_EX",
            "PLATA_18,PLATA",
            "PAYSCROW_TRANSGRAN,PAYSCROW",
            "PAY_LEE_QR,PAY_LEE",
            "PW_PAY,PW_PAY",
            "VIATRUM,VIATRUM"
    })
    @DisplayName("Метод должен вернуть провайдера кабинета.")
    void of_shouldReturnProvider(ProviderAccount account, Provider expected) {
        assertEquals(expected, Provider.of(account));
    }
}
