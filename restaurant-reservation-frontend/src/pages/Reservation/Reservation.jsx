
import { useState, useEffect } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import Logo from "../../assets/images/Brand/Logo.png";
import "./Reservation.css";
import Calendar from "react-calendar";
import "react-calendar/dist/Calendar.css";


export default function Reservation() {
    const location = useLocation();
    const navigate = useNavigate();
    const restaurant = location.state?.restaurant;

    const [member, setMember] = useState(null);
    const [date, setDate] = useState(null);
    const [time, setTime] = useState("");
    const [headcount, setHeadcount] = useState(2);
    const [seatType, setSeatType] = useState("HALL");
    const tileDisabled = ({ date }) => {
        const today = new Date();
        today.setHours(0, 0, 0, 0);
        const OneMonthsLater = new Date();
        OneMonthsLater.setMonth(today.getMonth() + 1);
        return date < today || date > OneMonthsLater;
    }
    const getMinTime = () => {
        const today = new Date();
        const selectedDate = new Date(date);

        if (
            today.getFullYear() === selectedDate.getFullYear() &&
            today.getMonth() === selectedDate.getMonth() &&
            today.getDate() === selectedDate.getDate()
        ) {
            const hours = String(today.getHours()).padStart(2, "0");
            const minutes = String(today.getMinutes()).padStart(2, "0");

            return `${hours}:${minutes}`;
        }

    return "00:00";
};

    useEffect(() => {
        const token = sessionStorage.getItem("accessToken");

        fetch("/api/members/me", {
            headers: {
                Authorization: `Bearer ${token}`
            }
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error("회원 정보를 불러오지 못했습니다.");
                }
                return response.json();
            })
            .then(data => setMember(data))
            .catch(error => console.error(error));
    }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();

    const response = await fetch("/api/reservation", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${sessionStorage.getItem("accessToken")}`
        },
        body: JSON.stringify({
            reservationDate: date,
            reservationTime: time,
            headcount: headcount,
            seatType: seatType,
            restaurantId: restaurant.id
        })
    });

    const result = await response.json();

    if (response.ok) {
        alert("예약이 완료되었습니다.");
        navigate("/");
    } else {
        alert(result.message);
    }
};

        
    

    return (
        <div className="reservation-page">
            <header className="reservation-header">
                <div
                    className="reservation-brand"
                    onClick={() => navigate("/")}
                >
                    <img src={Logo} alt="자리잡다 로고" />
                    <span>자리잡다</span>
                </div>
            </header>

            {!restaurant ? (
                <div className="reservation-container">
                    <h1>예약할 식당이 없습니다.</h1>
                    <p>식당 목록에서 예약할 식당을 선택해 주세요.</p>
                    <button
                        className="reservation-submit"
                        onClick={() => navigate("/RestaurantList")}
                    >
                        식당 목록으로 이동
                    </button>
                </div>
            ) : (
                <div className="reservation-container">
                    <h1>예약하기</h1>
                    <p>원하는 날짜와 시간을 선택해 주세요.</p>

                    <form onSubmit={handleSubmit}>
                        <label>예약자 이름</label>
                        <input
                            type="text"
                            value={member?.name || ""}
                            placeholder="회원 정보를 불러오는 중입니다."
                            readOnly
                        />

                        <label>예약 식당</label>
                        <div className="reservation-restaurant">
                            {restaurant.restaurantName}
                        </div>

                        <label>예약 날짜</label>
                        <Calendar
                            onChange={setDate}
                            value={date}
                            minDate={new Date()}
                            tileDisabled={tileDisabled}
                            locale="ko-KR"
                            formatDay={(locale, date) => date.getDate()}
                            formatShortWeekday={(locale, date) =>
                                ['일', '월', '화', '수', '목', '금', '토'][date.getDay()]
                            }
                            formatMonthYear={(locale, date) =>
                                `${date.getFullYear()}년 ${date.getMonth() + 1}월`
                            }
                        />

                        <label>예약 시간</label>
                        <input
                            type="time"
                            value={time}
                            min={getMinTime()}
                            onChange={(e) => setTime(e.target.value)}
                            required
                        />

                        <label>예약 인원</label>
                        <div className="reservation-headcount">
                            <button
                                type="button"
                                onClick={() => setHeadcount(Math.max(1, headcount - 1))}
                            >
                                -
                            </button>
                            <span>{headcount}명</span>
                            <button
                                type="button"
                                onClick={() => setHeadcount(Math.min(20, headcount + 1))}
                            >
                                +
                            </button>
                        </div>

                        <label>좌석 유형</label>
                        <div className="reservation-seat">
                            <button
                                type="button"
                                className={seatType === "ROOM" ? "active" : ""}
                                onClick={() => setSeatType("ROOM")}
                            >
                                룸
                            </button>
                            <button
                                type="button"
                                className={seatType === "HALL" ? "active" : ""}
                                onClick={() => setSeatType("HALL")}
                            >
                                홀
                            </button>
                        </div>

                        <button
                            type="submit"
                            className="reservation-submit"
                            disabled={!member}
                        >
                            예약 신청하기
                        </button>
                    </form>
                </div>
            )}
        </div>
    );

}