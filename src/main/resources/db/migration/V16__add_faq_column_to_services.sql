-- Change description column type to TEXT
ALTER TABLE services
    ALTER COLUMN description TYPE TEXT;

-- Add a new column for FAQ
ALTER TABLE services
    ADD COLUMN faq TEXT;
