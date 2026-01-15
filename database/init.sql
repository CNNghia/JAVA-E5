-- ============================================
-- DATABASE CREATION SCRIPT (SQL SERVER / T-SQL)
-- Tạo database và các bảng cho Product Inventory System
-- ============================================

-- Tạo database nếu chưa tồn tại (SQL Server)
IF DB_ID('summ2025productinventorydb') IS NULL
BEGIN
    CREATE DATABASE summ2025productinventorydb;
END
GO

USE summ2025productinventorydb;
GO

-- ============================================
-- TABLE: SystemAccounts
-- ============================================
IF OBJECT_ID('dbo.SystemAccounts', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.SystemAccounts (
        AccountID INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        Role INT NOT NULL,
        IsActive BIT NOT NULL CONSTRAINT DF_SystemAccounts_IsActive DEFAULT (1),
        Username NVARCHAR(100) NOT NULL,
        Email NVARCHAR(255) NOT NULL,
        Password NVARCHAR(255) NOT NULL
    );

    CREATE UNIQUE INDEX UX_SystemAccounts_Username ON dbo.SystemAccounts(Username);
    CREATE UNIQUE INDEX UX_SystemAccounts_Email ON dbo.SystemAccounts(Email);
    CREATE INDEX IX_SystemAccounts_Role ON dbo.SystemAccounts(Role);
END
GO

-- ============================================
-- TABLE: Category
-- ============================================
IF OBJECT_ID('dbo.Category', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.Category (
        CategoryID INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        CategoryName NVARCHAR(255) NOT NULL,
        Description NVARCHAR(500) NULL
    );

    CREATE INDEX IX_Category_CategoryName ON dbo.Category(CategoryName);
END
GO

-- ============================================
-- TABLE: Product
-- ============================================
IF OBJECT_ID('dbo.Product', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.Product (
        ProductID INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        CategoryID INT NOT NULL,
        Quantity INT NOT NULL CONSTRAINT DF_Product_Quantity DEFAULT (0),
        ReleaseDate DATE NULL,
        ProductName NVARCHAR(255) NOT NULL,
        Material NVARCHAR(100) NULL,
        Price DECIMAL(10,2) NOT NULL,
        CONSTRAINT FK_Product_Category FOREIGN KEY (CategoryID)
            REFERENCES dbo.Category(CategoryID)
            ON DELETE NO ACTION
            ON UPDATE CASCADE
    );

    CREATE INDEX IX_Product_CategoryID ON dbo.Product(CategoryID);
    CREATE INDEX IX_Product_ProductName ON dbo.Product(ProductName);
    CREATE INDEX IX_Product_Price ON dbo.Product(Price);
END
GO

-- ============================================
-- INSERT SAMPLE DATA
-- ============================================

-- Insert Categories (nếu chưa có)
IF NOT EXISTS (SELECT 1 FROM dbo.Category)
BEGIN
    INSERT INTO dbo.Category (CategoryName, Description) VALUES
    (N'Electronics', N'Electronic devices and gadgets'),
    (N'Clothing', N'Apparel and fashion items'),
    (N'Food & Beverages', N'Food and drink products'),
    (N'Books', N'Books and publications'),
    (N'Sports', N'Sports and fitness equipment');
END
GO

-- Insert SystemAccounts (nếu chưa có)
-- Password gốc: 123456
-- BCrypt hash: $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
IF NOT EXISTS (SELECT 1 FROM dbo.SystemAccounts)
BEGIN
    INSERT INTO dbo.SystemAccounts (Role, IsActive, Username, Email, Password) VALUES
    (1, 1, N'admin', N'admin@system.com', N'$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
    (2, 1, N'manager', N'manager@system.com', N'$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
    (3, 1, N'analyst', N'analyst@system.com', N'$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');
END
GO

-- Insert Products (nếu chưa có)
IF NOT EXISTS (SELECT 1 FROM dbo.Product)
BEGIN
    INSERT INTO dbo.Product (CategoryID, Quantity, ReleaseDate, ProductName, Material, Price) VALUES
    (1, 50, '2024-01-15', N'Smartphone Pro', N'Metal', 999.99),
    (1, 30, '2024-02-20', N'Laptop Ultra', N'Aluminum', 1499.99),
    (2, 100, '2024-03-10', N'Cotton T-Shirt', N'Cotton', 29.99),
    (2, 75, '2024-03-15', N'Denim Jeans', N'Denim', 79.99),
    (3, 200, '2024-04-01', N'Organic Coffee', N'Coffee Beans', 15.99),
    (4, 40, '2024-01-20', N'Java Programming Guide', N'Paper', 49.99),
    (5, 60, '2024-02-25', N'Yoga Mat', N'Rubber', 34.99);
END
GO

-- ============================================
-- NOTES
-- ============================================
-- Role mapping:
--   1 = admin (Full access: CRUD + search)
--   2 = manager (Full access: CRUD + search)
--   3 = analyst (Read + search only)
--   Others = No token issued
-- ProductName validation: ^[A-Z][a-zA-Z0-9\s]{2,50}$
