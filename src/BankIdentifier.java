import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class BankIdentifier {
    private Map<String, Set<String>> moduleBankMap = new HashMap<>();

    public boolean isBankIdentifierInUse(String moduleIdentifier, String bankIdentifier) {
        Set<String> bankIdentifiers = moduleBankMap.get(moduleIdentifier);
        return bankIdentifiers != null && bankIdentifiers.contains(bankIdentifier);
    }

    public void addBankIdentifier(String moduleIdentifier, String bankIdentifier) {
        Set<String> bankIdentifiers = moduleBankMap.computeIfAbsent(moduleIdentifier, k -> new HashSet<>());
        bankIdentifiers.add(bankIdentifier);
    }

    // Method to get bank identifiers associated with a module
    public Set<String> getBankIdentifiersForModule(String moduleIdentifier) {
        return moduleBankMap.getOrDefault(moduleIdentifier, new HashSet<>());
    }
    public void removeBankIdentifier(String moduleIdentifier, String bankIdentifier) {
        Set<String> bankIdentifiers = moduleBankMap.get(moduleIdentifier);
        if (bankIdentifiers != null) {
            bankIdentifiers.remove(bankIdentifier);
            if (bankIdentifiers.isEmpty()) {
                moduleBankMap.remove(moduleIdentifier);
            }
        }
    }
}
