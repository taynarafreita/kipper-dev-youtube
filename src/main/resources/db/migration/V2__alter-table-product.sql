ALTER TABLE product
  ALTER COLUMN id TYPE uuid USING id::uuid;
