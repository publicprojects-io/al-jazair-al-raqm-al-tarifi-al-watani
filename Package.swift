// swift-tools-version:5.9
import PackageDescription

let package = Package(
    name: "al-jazair-al-raqm-al-tarifi-al-watani-with-swift",
    platforms: [.macOS(.v10_15), .iOS(.v13), .tvOS(.v13), .watchOS(.v6)],
    products: [
        .library(name: "PublicProjectsAlJazairAlRaqmAlTarifiAlWatani", targets: ["PublicProjectsAlJazairAlRaqmAlTarifiAlWatani"]),
    ],
    targets: [
        .target(name: "PublicProjectsAlJazairAlRaqmAlTarifiAlWatani", path: "implementations/swift/Sources/PublicProjectsAlJazairAlRaqmAlTarifiAlWatani"),
        .testTarget(name: "PublicProjectsAlJazairAlRaqmAlTarifiAlWataniTests", dependencies: ["PublicProjectsAlJazairAlRaqmAlTarifiAlWatani"], path: "implementations/swift/Tests/PublicProjectsAlJazairAlRaqmAlTarifiAlWataniTests"),
    ]
)
