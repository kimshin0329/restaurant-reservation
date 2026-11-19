
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import Logo from "../../assets/images/Brand/Logo.png";
import "./RestaurantList.css";

export default function RestaurantList() {
    const [restaurants, setRestaurants] = useState([]);
    const navigate = useNavigate();

    useEffect(() => {
        const fetchRestaurants = async () => {
            try {
                const response = await fetch("/api/restaurant");

                if (!response.ok) {
                    throw new Error("식당 목록을 불러오지 못했습니다.");
                }

                const data = await response.json();
                setRestaurants(data);
            } catch (error) {
                console.error(error);
            }
        };

        fetchRestaurants();
    }, []);

    return (
        <div className="restaurant-container">
            <div
                className="restaurant-brand"
                onClick={() => navigate("/")}
            >
                <img src={Logo} alt="자리잡다 로고" />
                <span>자리잡다</span>
            </div>

            <div className="restaurant-intro">
                <span className="intro-label">FIND YOUR TABLE</span>

                <h1>
                    오늘은 어디에서
                    <br />
                    식사할까요?
                </h1>

                <p>
                    마음에 드는 식당을 찾아 특별한 시간을 예약해 보세요.
                </p>
            </div>

            <div className="restaurant-section-title">
                <h2>등록된 레스토랑</h2>
                <span>RESTAURANTS</span>
            </div>

            <div className="restaurant-list">
                {restaurants.length > 0 ? (
                    restaurants.map((restaurant) => (
                        <div className="restaurant-card" key={restaurant.id}>
                            <div className="restaurant-card-icon">
                                🍽️
                            </div>

                            <div className="restaurant-card-content">
                                <h3>{restaurant.restaurantName}</h3>

                                <p>
                                    <span>주소</span>
                                    {restaurant.restaurantAddress}
                                </p>

                                <p>
                                    <span>전화번호</span>
                                    {restaurant.restaurantPhone}
                                </p>

                                <button
                                    className="restaurant-reserve-button"
                                    onClick={() =>
                                        navigate("/Reservation", {
                                            state: { restaurant }
                                        })
                                    }
                                >
                                    예약하기
                                </button>
                            </div>
                        </div>
                    ))
                ) : (
                    <p className="empty-message">
                        아직 등록된 식당이 없습니다.
                    </p>
                )}
            </div>
        </div>
    );
}
