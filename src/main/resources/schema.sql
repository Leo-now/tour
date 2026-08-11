USE [HSF302_20289_PE]
DROP TABLE IF EXISTS tours;

/****** Object:  Table [dbo].[tours]    Script Date: 3/15/2026 9:13:54 PM ******/
SET ANSI_NULLS ON

SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[tours](
	[tour_id] [int] IDENTITY(1,1) NOT NULL,
	[tour_name] [nvarchar](200) NOT NULL,
	[destination] [nvarchar](200) NOT NULL,
	[capacity] [int] NOT NULL,
	[duration] [int] NOT NULL,
	[start_date] [date] NOT NULL,
	[price] [float] NOT NULL,
	[status] [nvarchar](10) NOT NULL,
PRIMARY KEY CLUSTERED 
(
	[tour_id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY],
UNIQUE NONCLUSTERED 
(
	[tour_name] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
-- chữ N đứng trước là cái nào là chuỗi mới được là N   year là phải để trong ngoặc vuông

INSERT INTO tours (tour_name, destination, duration,price,capacity ,start_date, status)
VALUES (N'Ha Long Bay Discovery', N'Ha Long Bay', 2, 200, 200, '2026-03-20', N'Active');