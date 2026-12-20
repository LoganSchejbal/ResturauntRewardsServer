IF DB_ID('Rewards_System') IS NULL BEGIN CREATE DATABASE Rewards_System;
END 
GO

USE Rewards_System;
GO

DROP TABLE IF EXISTS Orders;
DROP TABLE IF EXISTS Members;
DROP TABLE IF EXISTS RewardItems;
DROP TABLE IF EXISTS RewardSettings;

CREATE TABLE Members (
    PhoneNumber VARCHAR(20) PRIMARY KEY,
    FirstName VARCHAR(25) NOT NULL,
    LastName VARCHAR(25) NOT NULL,
    Birthday DATE NOT NULL,
    EmailAddress VARCHAR(40) NOT NULL
);
CREATE TABLE RewardItems(
    RewardID INT IDENTITY PRIMARY KEY,
    RewardName VARCHAR(40) NOT NULL,
    RewardImage VARBINARY(MAX),
    RewardPrice INT NOT NULL
);
CREATE TABLE Orders(
    ID INT IDENTITY(100, 1) PRIMARY KEY,
    MemberID VARCHAR(20) NOT NULL,
    LocalOrderID INT NOT NULL,
    OrderDate DATE NOT NULL,
    Total DECIMAL(10, 2) NOT NULL,
    PointsAwarded INT NOT NULL,
    PointsUsed INT NOT NULL,
    CONSTRAINT FK_O_MEMBERID FOREIGN KEY (MemberID) REFERENCES Members(PhoneNumber)
);
CREATE TABLE RewardSettings(
    SettingsID TINYINT PRIMARY KEY,
    PointsRatio DECIMAL(10, 4) NOT NULL,
    PointsLifetime INT NOT NULL,
    CONSTRAINT SingleRow_RewardSettings CHECK (SettingsID = 1),
    CONSTRAINT PointsRatioCheck_RewardSettings CHECK (PointsRatio >= 0),
    CONSTRAINT PointsLifetime_RewardSettings CHECK (PointsLifetime > 0)
)

