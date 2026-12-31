// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "JanusUI",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "JanusUI",
            targets: ["JanusUI"]
        ),
    ],
    targets: [
        .target(
            name: "JanusUI",
            path: "ios/JanusUI/Sources/JanusUI"
        ),
        .testTarget(
            name: "JanusUITests",
            dependencies: ["JanusUI"],
            path: "ios/JanusUI/Tests/JanusUITests"
        ),
    ]
)
