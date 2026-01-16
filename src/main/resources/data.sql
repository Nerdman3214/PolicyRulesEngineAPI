INSERT INTO policy_rules (id, policy_type, condition, decision, severity, message) VALUES
 ('AUTO_AGE_UNDER_25', 'AUTO', 'age < 25', 'REVIEW', 'MEDIUM', 'Drivers under 25 require manual review'),
 ('AUTO_LOW_CREDIT', 'AUTO', 'creditScore < 600', 'REVIEW', 'HIGH', 'Low credit score'),
 ('AUTO_HIGH_ACCIDENTS', 'AUTO', 'accidents > 1', 'INELIGIBLE', 'HIGH', 'Too many accidents'),
 ('AUTO_HIGH_RISK_ZIP', 'AUTO', 'zipCode == "78701"', 'REVIEW', 'MEDIUM', 'High-risk zip code');
