USE currency_converter;

SELECT * FROM Currency;

SELECT * FROM Currency
WHERE abbreviation = 'EUR';

SELECT COUNT(*) FROM Currency;

SELECT * FROM Currency
ORDER BY rate_to_usd DESC
LIMIT 1;
